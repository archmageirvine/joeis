package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210085 Number of (n+1)X8 0..3 arrays containing all values 0..3 with every 2X2 subblock having one, three or four distinct values, and new values 0..3 introduced in row major order.
 * four distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A210085 extends ArraySelector {

  /** Construct the sequence. */
  public A210085() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 3, 4), 1, n -> new int[] {n + 1, 8});
  }
}
