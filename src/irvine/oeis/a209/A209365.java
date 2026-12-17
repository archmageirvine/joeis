package irvine.oeis.a209;

import irvine.oeis.array.CityBlockRectangles;

/**
 * A209365 T(n,k) = Number of n X k 1..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209365 extends CityBlockRectangles {

  /** Construct the sequence. */
  public A209365() {
    super(1, 3);
  }
}
