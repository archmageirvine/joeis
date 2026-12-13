package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206077 Number of (n+1)X(n+1) 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock equal to one.
 * @author Gregory Morse
 */
public class A206077 extends ArraySelector {

  /** Construct the sequence. */
  public A206077() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE), 1, 1, n -> new int[] {n, n}, true);
  }
}
