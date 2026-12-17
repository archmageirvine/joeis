package irvine.oeis.a236;

import irvine.oeis.BlockConstraintArray;
import irvine.oeis.BlockConstraintArray.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236007 Number of (n+1)X(5+1) 0..3 arrays with the minimum plus the maximum equal to the lower median plus the upper median in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236007 extends ArraySelector {

  /** Construct the sequence. */
  public A236007() {
    super(1, new BlockConstraintArray(1, 2, 2, 4, Rule.BALANCED_EXTREMES, false, false), 1, n -> new int[] {n + 1, 6});
  }
}
