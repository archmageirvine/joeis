package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A237388 Number of (n+1) X (4+1) 0..2 arrays colored with the maximum plus the upper median minus the minimum of every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A237388 extends ArraySelector {

  /** Construct the sequence. */
  public A237388() {
    super(1, new RankedBlockColorArray(3, -1, 0, 1, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
