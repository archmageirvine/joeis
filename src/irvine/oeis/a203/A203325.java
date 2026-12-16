package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203325 Number of nX3 0..2 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A203325 extends ArraySelector {

  /** Construct the sequence. */
  public A203325() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 2), 1, n -> new int[] {n, 3});
  }
}
