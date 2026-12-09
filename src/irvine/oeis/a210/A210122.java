package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210122 Number of (n+1)X6 0..3 arrays with every 2X2 subblock having two or four distinct values, and new values 0..3 introduced in row major order.
 * 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210122 extends ArraySelector {

  /** Construct the sequence. */
  public A210122() {
    super(1, new ColorOrbitBlockArray(4, false, 2, 4), 1, n -> new int[] {n + 1, 6});
  }
}
