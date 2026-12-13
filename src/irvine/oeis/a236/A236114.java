package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236114 Number of (n+1)X(2+1) 0..3 arrays colored with the difference of the maximum and the upper median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236114 extends ArraySelector {

  /** Construct the sequence. */
  public A236114() {
    super(1, new RankedBlockColorArray(4, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
