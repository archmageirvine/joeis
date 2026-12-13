package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236703 Number of (n+1)X(6+1) 0..2 arrays colored with the maximum plus the lower median minus the upper median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236703 extends ArraySelector {

  /** Construct the sequence. */
  public A236703() {
    super(1, new RankedBlockColorArray(3, 0, 1, -1, 1), 1, 1, n -> new int[] {n, 6}, true);
  }
}
