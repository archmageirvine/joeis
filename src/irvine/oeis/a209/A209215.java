package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A209215 T(n,k)=Number of nXk 1..7 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209215 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A209215() {
    super(1, 7);
  }
}
