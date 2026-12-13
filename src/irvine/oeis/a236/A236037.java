package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236037 Number of (n+1)X(1+1) 0..3 arrays colored with the difference of the upper median and the lower median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236037 extends ArraySelector {

  /** Construct the sequence. */
  public A236037() {
    super(1, new RankedBlockColorArray(4, 0, -1, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
