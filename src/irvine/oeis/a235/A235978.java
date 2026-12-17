package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235978 Number of (n+1)X(5+1) 0..2 arrays with the upper median equal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235978 extends ArraySelector {

  /** Construct the sequence. */
  public A235978() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.EQUAL_MEDIANS, false, true, 1), 1, n -> new int[] {n + 1, 6});
  }
}
