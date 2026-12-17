package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209212 Number of nX1 1..7 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209212 extends ArraySelector {

  /** Construct the sequence. */
  public A209212() {
    super(1, new CityBlockMatches(1, 7), 1, 1, n -> new int[] {n, 1}, true);
  }
}
