package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209057 Number of nX3 1..6 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209057 extends ArraySelector {

  /** Construct the sequence. */
  public A209057() {
    super(1, new CityBlockSubsets(1, 6), 1, 1, n -> new int[] {n, 3}, true);
  }
}
