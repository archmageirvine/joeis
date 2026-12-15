package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202577
 * @author Gregory Morse
 */
public class A202577 extends ArraySelector {

  /** Construct the sequence. */
  public A202577() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 3), 1, n -> new int[] {n, 3});
  }
}
