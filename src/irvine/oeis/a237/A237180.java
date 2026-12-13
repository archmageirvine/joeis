package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237180 Number of (n+1)X(5+1) 0..2 arrays colored with the maximum plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237180 extends ArraySelector {

  /** Construct the sequence. */
  public A237180() {
    super(1, new RankedBlockColorArray(3, 1, -1, 0, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
