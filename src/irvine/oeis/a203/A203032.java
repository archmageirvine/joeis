package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203032
 * @author Gregory Morse
 */
public class A203032 extends ArraySelector {

  /** Construct the sequence. */
  public A203032() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 3), 1, n -> new int[] {2, n});
  }
}
