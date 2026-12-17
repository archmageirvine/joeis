package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183837 Number of (n+1)X(n+1) binary arrays with each element of every 2X2 subblock being the sum mod 2 of two others.
 * @author Gregory Morse
 */
public class A183837 extends ArraySelector {

  /** Construct the sequence. */
  public A183837() {
    super(1, new BlockConstraintArray(1, 2, 2, 2, Rule.PAIR_SUM_MOD, false, false, 2), 1, n -> new int[] {n + 1, n + 1});
  }
}
