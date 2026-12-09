package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210171 Number of (n+1)X6 0..3 arrays containing all values 0..3 with every 2X2 subblock having two or four distinct values, and new values 0..3 introduced in row major order.
 * distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210171 extends ArraySelector {

  /** Construct the sequence. */
  public A210171() {
    super(1, new ColorOrbitBlockArray(4, true, 2, 4), 1, n -> new int[] {n + 1, 6});
  }
}
