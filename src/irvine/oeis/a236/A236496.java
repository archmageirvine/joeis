package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236496 Number of (n+1)X(2+1) 0..3 arrays colored with the sum of the maximum and minimum values of each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236496 extends ArraySelector {

  /** Construct the sequence. */
  public A236496() {
    super(1, new RankedBlockColorArray(4, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 2}, true);
  }
}
