package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209021 Number of n X 2 1..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209021 extends ArraySelector {

  /** Construct the sequence. */
  public A209021() {
    super(1, new CityBlockSubsets(1, 5), 1, 1, n -> new int[] {n, 2}, true);
  }
}
