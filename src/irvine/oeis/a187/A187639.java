package irvine.oeis.a187;

import irvine.oeis.ConstantThreeByThreeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187639 Number of (n+2)X(n+2) 0..2 arrays with each 3X3 subblock having sum 9.
 * @author Gregory Morse
 */
public class A187639 extends ArraySelector {

  /** Construct the sequence. */
  public A187639() {
    super(1, new ConstantThreeByThreeSumArray(1, 1, 1, 3, 9), 1, n -> new int[] {n + 2, n + 2});
  }
}
