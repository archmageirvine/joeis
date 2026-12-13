package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236608 Number of (n+1) X (5+1) 0..2 arrays colored with the maximum plus the lower median minus the minimum of every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236608 extends ArraySelector {

  /** Construct the sequence. */
  public A236608() {
    super(1, new RankedBlockColorArray(3, -1, 1, 0, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
