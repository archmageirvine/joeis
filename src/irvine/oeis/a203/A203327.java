package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203327
 * @author Gregory Morse
 */
public class A203327 extends ArraySelector {

  /** Construct the sequence. */
  public A203327() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 2), 1, n -> new int[] {n, 5});
  }
}
