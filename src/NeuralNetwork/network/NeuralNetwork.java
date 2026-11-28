package NeuralNetwork.network;

import NeuralNetwork.layers.Layer;
import NeuralNetwork.layers.MatrixUtility;
import Pokemon.Battle;

import java.util.List;
import java.util.function.Function;

import static NeuralNetwork.layers.MatrixUtility.add;
import static NeuralNetwork.layers.MatrixUtility.multiply;

public class NeuralNetwork implements Function<Battle, Integer> {

    List<Layer> _layers;
    double scaleFactor;
    final int side;
    final Function<Battle,double[]> inputConversion;
    final Function<Battle, Integer> algorithm;

    public NeuralNetwork(List<Layer> _layers, double scaleFactor, int side, Function<Battle,double[]> inputConversion, Function<Battle,Integer> algorithm) {
        this._layers = _layers;
        this.scaleFactor = scaleFactor;
        this.side = side;
        this.inputConversion = inputConversion;
        this.algorithm = algorithm;
        linkLayers();
    }

    private void linkLayers(){

        if(_layers.size() <= 1){
            return;
        }

        for(int i = 0; i < _layers.size(); i++){
            if(i == 0){
                _layers.get(i).set_nextLayer(_layers.get(i+1));
            } else if (i == _layers.size()-1){
                _layers.get(i).set_previousLayer(_layers.get(i-1));
            } else {
                _layers.get(i).set_previousLayer(_layers.get(i-1));
                _layers.get(i).set_nextLayer(_layers.get(i+1));
            }
        }
    }

    public double[] getErrors(double[] networkOutput, int correctAnswer){
        int numClasses = networkOutput.length;

        double[] expected = new double[numClasses];

        expected[correctAnswer] = 1;

        return add(networkOutput, multiply(expected, -1));
    }

    private int getMaxIndex(double[] in){

        double max = 0;
        int index = 0;

        for(int i = 0; i < in.length; i++){
            if(in[i] >= max){
                max = in[i];
                index = i;
            }

        }

        return index;
    }

    @Override
    public Integer apply(Battle battle){
        double[] data = (MatrixUtility.multiply(inputConversion.apply(battle), (1.0/scaleFactor)));
        double[] out = _layers.get(0).getOutput(data);
        return getMaxIndex(out);
    }

    public float test (List<Battle> battles){
        int correct = 0;

        for(Battle battle: battles){
            int guess = apply(battle);

            if(guess == algorithm.apply(battle)){
                correct++;
            }
        }

        return((float)correct/battles.size());
    }

    public void train (List<Battle> battles){

        for(Battle battle : battles){
            double[] data = (MatrixUtility.multiply(inputConversion.apply(battle), (1.0/scaleFactor)));
            double[] out = _layers.get(0).getOutput(data);
            double[] dldO = getErrors(out, algorithm.apply(battle));

            _layers.get((_layers.size()-1)).backPropagation(dldO);
        }

    }

}
