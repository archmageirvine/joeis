package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236324 Number of (n+1) X (2+1) 0..1 arrays colored with the sum of the upper and lower median values of each 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236324 extends ArraySelector {

  /** Construct the sequence. */
  public A236324() {
    super(1, new RankedBlockColorArray(2, 0, 1, 1, 0), 1, 1, n -> new int[] {n, 2}, true);
  }
}
