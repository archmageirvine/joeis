package irvine.oeis.a209;

import irvine.oeis.array.CityBlockSubsets;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209217 Number of nX2 0..7 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209217 extends ArraySelector {

  /** Construct the sequence. */
  public A209217() {
    super(1, new CityBlockSubsets(0, 7), 1, 1, n -> new int[] {n, 2}, true);
  }
}
