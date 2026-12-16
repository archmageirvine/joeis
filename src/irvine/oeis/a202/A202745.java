package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202745 Number of 4Xn 0..1 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A202745 extends ArraySelector {

  /** Construct the sequence. */
  public A202745() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {4, n});
  }
}
