package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203496 Number of 6Xn 0..2 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A203496 extends ArraySelector {

  /** Construct the sequence. */
  public A203496() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {6, n});
  }
}
