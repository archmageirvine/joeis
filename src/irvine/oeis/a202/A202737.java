package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202737
 * @author Gregory Morse
 */
public class A202737 extends ArraySelector {

  /** Construct the sequence. */
  public A202737() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {n, 3});
  }
}
