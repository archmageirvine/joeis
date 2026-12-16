package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203497 Number of 7Xn 0..2 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A203497 extends ArraySelector {

  /** Construct the sequence. */
  public A203497() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {7, n});
  }
}
