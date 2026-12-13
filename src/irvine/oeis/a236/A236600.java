package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236600 Number of (n+1)X(4+1) 0..3 arrays colored with the maximum plus the upper median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236600 extends ArraySelector {

  /** Construct the sequence. */
  public A236600() {
    super(1, new RankedBlockColorArray(4, 0, 0, 1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
