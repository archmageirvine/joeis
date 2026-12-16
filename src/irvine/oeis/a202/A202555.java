package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202555 Number of nX3 0,1 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202555 extends ArraySelector {

  /** Construct the sequence. */
  public A202555() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 1), 1, n -> new int[] {n, 3});
  }
}
