package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202748
 * @author Gregory Morse
 */
public class A202748 extends ArraySelector {

  /** Construct the sequence. */
  public A202748() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {7, n});
  }
}
