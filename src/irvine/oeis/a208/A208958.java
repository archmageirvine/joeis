package irvine.oeis.a208;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208958 Number of nX2 0..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A208958 extends ArraySelector {

  /** Construct the sequence. */
  public A208958() {
    super(1, new CityBlockSubsets(0, 5), 1, 1, n -> new int[] {n, 2}, true);
  }
}
