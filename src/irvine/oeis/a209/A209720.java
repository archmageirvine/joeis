package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A209720 T(n,k)=Number of nXk 0..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209720 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A209720() {
    super(0, 4);
  }
}
