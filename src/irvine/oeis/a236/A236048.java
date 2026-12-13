package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236048 Number of (n+1) X (1+1) 0..2 arrays colored with the difference of the maximum and minimum in each 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236048 extends ArraySelector {

  /** Construct the sequence. */
  public A236048() {
    super(1, new RankedBlockColorArray(3, -1, 0, 0, 1), 1, 1, n -> new int[] {n, 1}, true);
  }
}
