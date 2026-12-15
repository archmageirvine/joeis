package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202739
 * @author Gregory Morse
 */
public class A202739 extends ArraySelector {

  /** Construct the sequence. */
  public A202739() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {n, 5});
  }
}
