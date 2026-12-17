package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A209054 T(n,k)=Number of nXk 0..6 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209054 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A209054() {
    super(0, 6);
  }
}
