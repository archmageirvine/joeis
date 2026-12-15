package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203490
 * @author Gregory Morse
 */
public class A203490 extends ArraySelector {

  /** Construct the sequence. */
  public A203490() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {n, 7});
  }
}
