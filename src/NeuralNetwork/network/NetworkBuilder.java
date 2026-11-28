package NeuralNetwork.network;


import NeuralNetwork.layers.FullyConnectedLayer;
import NeuralNetwork.layers.Layer;
import Pokemon.Battle;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class NetworkBuilder {

    private NeuralNetwork net;
    private int _inputSize;
    private double _scaleFactor;
    List<Layer> _layers;
    private final int side;
    private final Function<Battle,double[]> inputConversion;
    private final Function<Battle, Integer> algorithm;

    public NetworkBuilder(int _inputSize, double _scaleFactor, int side, Function<Battle,double[]> inputConversion, Function<Battle, Integer> algorithm) {
        this._inputSize = _inputSize;
        this._scaleFactor = _scaleFactor;
        _layers = new ArrayList<>();
        this.side = side;
        this.inputConversion = inputConversion;
        this.algorithm = algorithm;
    }



    public void addFullyConnectedLayer(int outLength, double learningRate, long SEED){
        if(_layers.isEmpty()) {
            _layers.add(new FullyConnectedLayer(_inputSize, outLength, SEED, learningRate));
        } else {
            Layer prev = _layers.get(_layers.size()-1);
            _layers.add(new FullyConnectedLayer(prev.getOutputElements(), outLength, SEED, learningRate));
        }

    }

    public NeuralNetwork build(){
        net = new NeuralNetwork(_layers, _scaleFactor, side, inputConversion, algorithm);
        return net;
    }

}
