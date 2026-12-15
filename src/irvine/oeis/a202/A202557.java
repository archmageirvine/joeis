package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202557
 * @author Gregory Morse
 */
public class A202557 extends ArraySelector {

  /** Construct the sequence. */
  public A202557() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 1), 1, n -> new int[] {n, 5});
  }
}
