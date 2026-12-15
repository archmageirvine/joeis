package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203493
 * @author Gregory Morse
 */
public class A203493 extends ArraySelector {

  /** Construct the sequence. */
  public A203493() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {3, n});
  }
}
