package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236591 Number of (n+1)X(3+1) 0..3 arrays colored with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236591 extends ArraySelector {

  /** Construct the sequence. */
  public A236591() {
    super(1, new RankedBlockColorArray(4, 1, -1, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
