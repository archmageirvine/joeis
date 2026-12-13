package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236139 Number of (n+1)X(1+1) 0..3 arrays colored with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236139 extends ArraySelector {

  /** Construct the sequence. */
  public A236139() {
    super(1, new RankedBlockColorArray(4, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
