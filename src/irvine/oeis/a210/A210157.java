package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210157 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having two or three distinct values, and new values 0..3 introduced in row major order.
 * values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210157 extends ArraySelector {

  /** Construct the sequence. */
  public A210157() {
    super(1, new ColorOrbitBlockArray(4, false, 2, 3), 1, n -> new int[] {n + 1, n + 1});
  }
}
