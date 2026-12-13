package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236196 Number of (n+1) X (2+1) 0..3 arrays colored with the upper median plus the lower median minus the minimum of every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236196 extends ArraySelector {

  /** Construct the sequence. */
  public A236196() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 0), 1, 1, n -> new int[] {n, 2}, true);
  }
}
