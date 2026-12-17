package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209362 Number of nX3 1..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209362 extends ArraySelector {

  /** Construct the sequence. */
  public A209362() {
    super(1, new CityBlockMatches(1, 3), 1, 1, n -> new int[] {n, 3}, true);
  }
}
