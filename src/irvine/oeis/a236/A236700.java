package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236700 Number of (n+1)X(3+1) 0..2 arrays colored with the maximum plus the lower median minus the upper median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236700 extends ArraySelector {

  /** Construct the sequence. */
  public A236700() {
    super(1, new RankedBlockColorArray(3, 0, 1, -1, 1), 1, 1, n -> new int[] {n, 3}, true);
  }
}
