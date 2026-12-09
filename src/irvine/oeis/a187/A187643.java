package irvine.oeis.a187;

import irvine.oeis.ConstantThreeByThreeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187643 Number of (n+2) X 6 0..2 arrays with each 3 X 3 subblock having a sum of 9.
 * @author Gregory Morse
 */
public class A187643 extends ArraySelector {

  /** Construct the sequence. */
  public A187643() {
    super(1, new ConstantThreeByThreeSumArray(1, 1, 1, 3, 9), 1, n -> new int[] {n + 2, 6});
  }
}
