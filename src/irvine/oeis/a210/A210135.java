package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210135 Number of (n+1)X(n+1) 0..3 arrays containing all values 0..3 with every 2X2 subblock having one, two or four distinct values, and new values 0..3 introduced in row major order.
 * four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210135 extends ArraySelector {

  /** Construct the sequence. */
  public A210135() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 2, 4), 1, n -> new int[] {n + 1, n + 1});
  }
}
