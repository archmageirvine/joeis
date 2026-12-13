package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236017 Number of (n+1)X(7+1) 0..2 arrays colored with the sum of the maximum and minimum values of each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236017 extends ArraySelector {

  /** Construct the sequence. */
  public A236017() {
    super(1, new RankedBlockColorArray(3, 1, 0, 0, 1), 1, 1, n -> new int[] {n, 7}, true);
  }
}
