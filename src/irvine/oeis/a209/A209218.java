package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A209218 T(n,k)=Number of nXk 0..7 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209218 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A209218() {
    super(0, 7);
  }
}
