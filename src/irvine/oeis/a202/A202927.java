package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202927
 * @author Gregory Morse
 */
public class A202927 extends ArraySelector {

  /** Construct the sequence. */
  public A202927() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, 4});
  }
}
