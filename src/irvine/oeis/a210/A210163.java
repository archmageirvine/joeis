package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210163 Number of (n+1)X7 0..3 arrays with every 2X2 subblock having two or three distinct values, and new values 0..3 introduced in row major order.
 * 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210163 extends ArraySelector {

  /** Construct the sequence. */
  public A210163() {
    super(1, new ColorOrbitBlockArray(4, false, 2, 3), 1, n -> new int[] {n + 1, 7});
  }
}
