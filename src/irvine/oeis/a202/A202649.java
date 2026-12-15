package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202649
 * @author Gregory Morse
 */
public class A202649 extends ArraySelector {

  /** Construct the sequence. */
  public A202649() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, n});
  }
}
