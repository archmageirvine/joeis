package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235894 Number of (n+1)X(n+1) 0..2 arrays with the minimum plus the maximum equal to the lower median plus the upper median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235894 extends ArraySelector {

  /** Construct the sequence. */
  public A235894() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.BALANCED_EXTREMES, false, false), 1, n -> new int[] {n + 1, n + 1});
  }
}
