package irvine.oeis.a208;

import irvine.oeis.array.CityBlockSubsets;

/**
 * A208960 T(n,k)=Number of nXk 0..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A208960 extends CityBlockSubsets {

  /** Construct the sequence. */
  public A208960() {
    super(0, 5);
  }
}
