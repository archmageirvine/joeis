package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210264 Number of (n+1)X6 0..3 arrays containing all values 0..3 with every 2X2 subblock having three distinct values, and new values 0..3 introduced in row major order.
 * values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210264 extends ArraySelector {

  /** Construct the sequence. */
  public A210264() {
    super(1, new ColorOrbitBlockArray(4, true, 3), 1, n -> new int[] {n + 1, 6});
  }
}
