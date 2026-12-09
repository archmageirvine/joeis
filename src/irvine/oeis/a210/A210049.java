package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210049 Number of (n+1)X6 0..2 arrays containing all values 0..2 with every 2X2 subblock having two distinct values, and new values 0..2 introduced in row major order.
 * values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210049 extends ArraySelector {

  /** Construct the sequence. */
  public A210049() {
    super(1, new ColorOrbitBlockArray(3, true, 2), 1, n -> new int[] {n + 1, 6});
  }
}
