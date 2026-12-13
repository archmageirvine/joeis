package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236130 Number of (n+1)X(1+1) 0..3 arrays colored with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236130 extends ArraySelector {

  /** Construct the sequence. */
  public A236130() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
