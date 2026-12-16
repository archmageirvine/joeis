package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202578 Number of nX4 0..3 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202578 extends ArraySelector {

  /** Construct the sequence. */
  public A202578() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 3), 1, n -> new int[] {n, 4});
  }
}
