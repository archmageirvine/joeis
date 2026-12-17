package irvine.oeis.a183;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183846 Number of (n+1)X(n+1) 0..3 arrays with each element of every 2X2 subblock being the sum mod 4 of two others.
 * @author Gregory Morse
 */
public class A183846 extends ArraySelector {

  /** Construct the sequence. */
  public A183846() {
    super(1, new BlockConstraintArray(1, 2, 2, 4, Rule.PAIR_SUM_MOD, false, false, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
