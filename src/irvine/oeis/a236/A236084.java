package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236084 Number of (n+1)X(2+1) 0..3 arrays colored with the difference of the upper median and the minimum in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236084 extends ArraySelector {

  /** Construct the sequence. */
  public A236084() {
    super(1, new RankedBlockColorArray(4, -1, 0, 1, 0), 1, 1, n -> new int[] {n, 2}, true);
  }
}
