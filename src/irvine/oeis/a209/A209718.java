package irvine.oeis.a209;

import irvine.oeis.array.CityBlockMatches;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209718 Number of n X 2 0..4 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209718 extends ArraySelector {

  /** Construct the sequence. */
  public A209718() {
    super(1, new CityBlockMatches(0, 4), 1, 1, n -> new int[] {n, 2}, true);
  }
}
