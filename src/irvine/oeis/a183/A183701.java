package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183701 Number of (n+1) X (n+1) 0..3 arrays with every 2 X 2 subblock nonsingular.
 * @author Gregory Morse
 */
public class A183701 extends ArraySelector {

  /** Construct the sequence. */
  public A183701() {
    super(1, new BlockConstraintArray(1, 1, 1, 4, Rule.NONSINGULAR, false, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
