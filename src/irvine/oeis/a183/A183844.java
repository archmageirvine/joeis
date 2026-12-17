package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183844 Number of (n+1) X 9 binary arrays with each element of every 2 X 2 subblock being the sum mod 2 of two others.
 * @author Gregory Morse
 */
public class A183844 extends ArraySelector {

  /** Construct the sequence. */
  public A183844() {
    super(1, new BlockConstraintArray(1, 2, 2, 2, Rule.PAIR_SUM_MOD, false, false, 2), 1, n -> new int[] {n + 1, 9});
  }
}
