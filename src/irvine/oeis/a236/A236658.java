package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236658 Number of (n+1)X(1+1) 0..2 arrays colored with the maximum plus the upper median plus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236658 extends ArraySelector {

  /** Construct the sequence. */
  public A236658() {
    super(1, new RankedBlockColorArray(3, 0, 1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
