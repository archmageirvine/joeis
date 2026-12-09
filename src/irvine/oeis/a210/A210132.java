package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210132 Number of (n+1) X 7 0..3 arrays with every 2 X 2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210132 extends ArraySelector {

  /** Construct the sequence. */
  public A210132() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 3, 4), 1, n -> new int[] {n + 1, 7});
  }
}
