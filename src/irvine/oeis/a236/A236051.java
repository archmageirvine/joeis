package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236051 Number of (n+1)X(4+1) 0..2 arrays colored with the difference of the maximum and minimum in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236051 extends ArraySelector {

  /** Construct the sequence. */
  public A236051() {
    super(1, new RankedBlockColorArray(3, -1, 0, 0, 1), 1, 1, n -> new int[] {n, 4}, true);
  }
}
