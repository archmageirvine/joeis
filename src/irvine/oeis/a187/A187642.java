package irvine.oeis.a187;

import irvine.oeis.ConstantThreeByThreeSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187642 Number of (n+2)X5 0..2 arrays with each 3X3 subblock having sum 9.
 * @author Gregory Morse
 */
public class A187642 extends ArraySelector {

  /** Construct the sequence. */
  public A187642() {
    super(1, new ConstantThreeByThreeSumArray(1, 1, 1, 3, 9), 1, n -> new int[] {n + 2, 5});
  }
}
