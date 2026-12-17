package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209022 Number of nX3 1..5 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209022 extends ArraySelector {

  /** Construct the sequence. */
  public A209022() {
    super(1, new CityBlockSubsets(1, 5), 1, 1, n -> new int[] {n, 3}, true);
  }
}
