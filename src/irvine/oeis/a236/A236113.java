package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236113 Number of (n+1)X(1+1) 0..3 arrays colored with the difference of the maximum and the upper median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236113 extends ArraySelector {

  /** Construct the sequence. */
  public A236113() {
    super(1, new RankedBlockColorArray(4, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
