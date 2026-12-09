package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210126 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210126 extends ArraySelector {

  /** Construct the sequence. */
  public A210126() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 3, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
