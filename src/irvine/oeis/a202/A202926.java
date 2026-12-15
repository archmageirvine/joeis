package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202926
 * @author Gregory Morse
 */
public class A202926 extends ArraySelector {

  /** Construct the sequence. */
  public A202926() {
    super(1, new AdjacentLineSums(Rule.UNEQUAL, 2), 1, n -> new int[] {n, 3});
  }
}
