package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A209394 T(n,k) = Number of n X k 1..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209394 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A209394() {
    super(1, 4);
  }
}
