package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202741 Number of n X 7 0..1 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A202741 extends ArraySelector {

  /** Construct the sequence. */
  public A202741() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {n, 7});
  }
}
