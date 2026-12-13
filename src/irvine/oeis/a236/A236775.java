package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236775 Number of (n+1)X(1+1) 0..2 arrays colored with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236775 extends ArraySelector {

  /** Construct the sequence. */
  public A236775() {
    super(1, new RankedBlockColorArray(3, 1, -1, 1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
