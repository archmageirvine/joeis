package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203608 Number of nX6 0,1 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A203608 extends ArraySelector {

  /** Construct the sequence. */
  public A203608() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 1), 1, n -> new int[] {n, 6});
  }
}
