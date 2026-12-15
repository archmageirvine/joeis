package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202713
 * @author Gregory Morse
 */
public class A202713 extends ArraySelector {

  /** Construct the sequence. */
  public A202713() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 3), 1, n -> new int[] {n, n});
  }
}
