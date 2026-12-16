package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202925 Number of nX2 0..2 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202925 extends ArraySelector {

  /** Construct the sequence. */
  public A202925() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, 2});
  }
}
