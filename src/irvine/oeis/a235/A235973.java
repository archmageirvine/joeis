package irvine.oeis.a235;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A235973 Number of (n+1) X (n+1) 0..2 arrays with the upper median equal to the lower median in every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A235973 extends ArraySelector {

  /** Construct the sequence. */
  public A235973() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.EQUAL_MEDIANS, false, true, 1), 1, n -> new int[] {n + 1, n + 1});
  }
}
