package irvine.oeis.a236;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236270 Number of (n+1)X(n+1) 0..2 arrays with the upper median unequal to the lower median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236270 extends ArraySelector {

  /** Construct the sequence. */
  public A236270() {
    super(1, new BlockConstraintArray(1, 2, 2, 3, Rule.EQUAL_MEDIANS, false, true, 0), 1, n -> new int[] {n + 1, n + 1});
  }
}
