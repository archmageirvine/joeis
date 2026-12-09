package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210106 Number of (n+1) X 8 0..2 arrays with every 2 X 2 subblock having one or three distinct values, and new values 0..2 introduced in row major order.
 * values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210106 extends ArraySelector {

  /** Construct the sequence. */
  public A210106() {
    super(1, new ColorOrbitBlockArray(3, false, 1, 3), 1, n -> new int[] {n + 1, 8});
  }
}
