package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236502 Number of (n+1)X(2+1) 0..3 arrays colored with the maximum plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236502 extends ArraySelector {

  /** Construct the sequence. */
  public A236502() {
    super(1, new RankedBlockColorArray(4, 1, -1, 0, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
