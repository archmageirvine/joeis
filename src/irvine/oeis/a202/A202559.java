package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202559
 * @author Gregory Morse
 */
public class A202559 extends ArraySelector {

  /** Construct the sequence. */
  public A202559() {
    super(1, new AdjacentLineSums(Rule.NONDECREASING, 1), 1, n -> new int[] {n, 7});
  }
}
