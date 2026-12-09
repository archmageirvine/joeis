package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210312 Number of (n+1)X(n+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having two or three distinct values, and new values 0..3 introduced in row major order.
 * distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210312 extends ArraySelector {

  /** Construct the sequence. */
  public A210312() {
    super(1, new ColorOrbitBlockArray(4, true, 2, 3), 1, n -> new int[] {n + 1, n + 1});
  }
}
