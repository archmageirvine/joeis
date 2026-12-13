package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237077 Number of (n+1)X(1+1) 0..2 arrays colored with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237077 extends ArraySelector {

  /** Construct the sequence. */
  public A237077() {
    super(1, new RankedBlockColorArray(3, 1, -1, -1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
