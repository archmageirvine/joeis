package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A203606
 * @author Gregory Morse
 */
public class A203606 extends ArraySelector {

  /** Construct the sequence. */
  public A203606() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 1), 1, n -> new int[] {n, 4});
  }
}
