package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202575 Number of n X n 0..3 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202575 extends ArraySelector {

  /** Construct the sequence. */
  public A202575() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 3), 1, n -> new int[] {n, n});
  }
}
