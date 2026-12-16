package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202929 Number of nX6 0..2 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202929 extends ArraySelector {

  /** Construct the sequence. */
  public A202929() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, 6});
  }
}
