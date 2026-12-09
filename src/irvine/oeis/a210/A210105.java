package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210105 Number of (n+1)X7 0..2 arrays with every 2X2 subblock having one or three distinct values, and new values 0..2 introduced in row major order.
 * 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210105 extends ArraySelector {

  /** Construct the sequence. */
  public A210105() {
    super(1, new ColorOrbitBlockArray(3, false, 1, 3), 1, n -> new int[] {n + 1, 7});
  }
}
