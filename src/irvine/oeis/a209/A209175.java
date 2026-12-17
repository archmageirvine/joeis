package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209175 Number of nX3 0..3 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209175 extends ArraySelector {

  /** Construct the sequence. */
  public A209175() {
    super(1, new CityBlockMatches(0, 3), 1, 1, n -> new int[] {n, 3}, true);
  }
}
