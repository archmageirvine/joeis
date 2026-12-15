package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202712
 * @author Gregory Morse
 */
public class A202712 extends ArraySelector {

  /** Construct the sequence. */
  public A202712() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {n, n});
  }
}
