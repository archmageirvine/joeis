package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236195 Number of (n+1)X(1+1) 0..3 arrays colored with the upper median plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236195 extends ArraySelector {

  /** Construct the sequence. */
  public A236195() {
    super(1, new RankedBlockColorArray(4, -1, 1, 1, 0), 1, 1, n -> new int[] {n, 1}, true);
  }
}
