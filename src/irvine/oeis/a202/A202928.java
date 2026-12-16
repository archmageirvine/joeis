package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202928 Number of n X 5 0..2 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202928 extends ArraySelector {

  /** Construct the sequence. */
  public A202928() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, 5});
  }
}
