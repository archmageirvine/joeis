package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236093 Number of (n+1)X(5+1) 0..2 arrays colored with the difference of the maximum and the upper median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236093 extends ArraySelector {

  /** Construct the sequence. */
  public A236093() {
    super(1, new RankedBlockColorArray(3, 0, 0, -1, 1), 1, 1, n -> new int[] {n, 5}, true);
  }
}
