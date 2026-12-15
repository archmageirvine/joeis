package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203037
 * @author Gregory Morse
 */
public class A203037 extends ArraySelector {

  /** Construct the sequence. */
  public A203037() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 3), 1, n -> new int[] {7, n});
  }
}
