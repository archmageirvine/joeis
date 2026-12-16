package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202635 Number of n X 5 0..3 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202635 extends ArraySelector {

  /** Construct the sequence. */
  public A202635() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 3), 1, n -> new int[] {n, 5});
  }
}
