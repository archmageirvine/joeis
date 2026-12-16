package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202556 Number of nX4 0,1 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202556 extends ArraySelector {

  /** Construct the sequence. */
  public A202556() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 1), 1, n -> new int[] {n, 4});
  }
}
