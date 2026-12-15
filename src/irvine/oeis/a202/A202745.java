package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202745
 * @author Gregory Morse
 */
public class A202745 extends ArraySelector {

  /** Construct the sequence. */
  public A202745() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {4, n});
  }
}
