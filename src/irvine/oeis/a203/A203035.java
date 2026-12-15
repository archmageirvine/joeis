package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203035
 * @author Gregory Morse
 */
public class A203035 extends ArraySelector {

  /** Construct the sequence. */
  public A203035() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 3), 1, n -> new int[] {5, n});
  }
}
