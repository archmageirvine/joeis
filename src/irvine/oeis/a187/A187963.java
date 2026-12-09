package irvine.oeis.a187;

import irvine.oeis.MonotoneSquareSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A187963 Half the number of (n+2)X10 binary arrays with no 3X3 subblock having a sum equal to any horizontal or vertical neighbor 3X3 subblock sum.
 * @author Gregory Morse
 */
public class A187963 extends ArraySelector {

  /** Construct the sequence. */
  public A187963() {
    super(1, new MonotoneSquareSumArray(1, 1, 1, 2, true, true), 1, n -> new int[] {n + 2, 10});
  }
}
