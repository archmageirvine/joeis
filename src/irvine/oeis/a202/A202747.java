package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202747
 * @author Gregory Morse
 */
public class A202747 extends ArraySelector {

  /** Construct the sequence. */
  public A202747() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {6, n});
  }
}
