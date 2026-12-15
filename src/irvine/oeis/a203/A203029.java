package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203029
 * @author Gregory Morse
 */
public class A203029 extends ArraySelector {

  /** Construct the sequence. */
  public A203029() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 3), 1, n -> new int[] {n, 5});
  }
}
