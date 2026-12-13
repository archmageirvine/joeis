package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236061 Number of (n+1) X (4+1) 0..2 arrays colored with the difference of the upper median and the minimum in each 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236061 extends ArraySelector {

  /** Construct the sequence. */
  public A236061() {
    super(1, new RankedBlockColorArray(3, -1, 0, 1, 0), 1, 1, n -> new int[] {n, 4}, true);
  }
}
