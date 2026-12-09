package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210011 Number of (n+1) X 8 0..2 arrays containing all values 0..2 with every 2 X 2 subblock having two or three distinct values, and new values 0..2 introduced in row major order.
 * distinct values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210011 extends ArraySelector {

  /** Construct the sequence. */
  public A210011() {
    super(1, new ColorOrbitBlockArray(3, true, 2, 3), 1, n -> new int[] {n + 1, 8});
  }
}
