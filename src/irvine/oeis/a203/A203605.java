package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203605
 * @author Gregory Morse
 */
public class A203605 extends ArraySelector {

  /** Construct the sequence. */
  public A203605() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 1), 1, n -> new int[] {n, 3});
  }
}
