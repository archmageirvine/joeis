package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203329 Number of nX7 0..2 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A203329 extends ArraySelector {

  /** Construct the sequence. */
  public A203329() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 2), 1, n -> new int[] {n, 7});
  }
}
