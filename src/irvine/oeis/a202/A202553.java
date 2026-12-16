package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202553 Number of n X n 0,1 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202553 extends ArraySelector {

  /** Construct the sequence. */
  public A202553() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 1), 1, n -> new int[] {n, n});
  }
}
