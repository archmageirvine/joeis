package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236614 Number of (n+1)X(4+1) 0..2 arrays colored with the maximum plus the upper median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236614 extends ArraySelector {

  /** Construct the sequence. */
  public A236614() {
    super(1, new RankedBlockColorArray(3, 0, 0, 1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
