package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210131 Number of (n+1)X6 0..3 arrays with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210131 extends ArraySelector {

  /** Construct the sequence. */
  public A210131() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 3, 4), 1, n -> new int[] {n + 1, 6});
  }
}
