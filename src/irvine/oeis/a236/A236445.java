package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236445 Number of (n+1)X(1+1) 0..3 arrays colored with the difference of the maximum and minimum in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236445 extends ArraySelector {

  /** Construct the sequence. */
  public A236445() {
    super(1, new RankedBlockColorArray(4, -1, 0, 0, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
