package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202579 Number of nX5 0..3 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202579 extends ArraySelector {

  /** Construct the sequence. */
  public A202579() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 3), 1, n -> new int[] {n, 5});
  }
}
