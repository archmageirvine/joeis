package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203488
 * @author Gregory Morse
 */
public class A203488 extends ArraySelector {

  /** Construct the sequence. */
  public A203488() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {n, 5});
  }
}
