package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202631
 * @author Gregory Morse
 */
public class A202631 extends ArraySelector {

  /** Construct the sequence. */
  public A202631() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 3), 1, n -> new int[] {n, n});
  }
}
