package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203487
 * @author Gregory Morse
 */
public class A203487 extends ArraySelector {

  /** Construct the sequence. */
  public A203487() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 2), 1, n -> new int[] {n, 4});
  }
}
