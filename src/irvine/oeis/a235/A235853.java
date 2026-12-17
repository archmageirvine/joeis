package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235853 Number of (n+1)X(4+1) 0..3 arrays with the upper median equal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A235853 extends ArraySelector {

  /** Construct the sequence. */
  public A235853() {
    super(1, new BlockConstraintArray(1, 2, 2, 4, Rule.EQUAL_MEDIANS, false, true, 1), 1, n -> new int[] {n + 1, 5});
  }
}
