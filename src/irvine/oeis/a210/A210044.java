package irvine.oeis.a210;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A210044 Number of (n+1)X(n+1) 0..2 arrays containing all values 0..2 with every 2X2 subblock having two distinct values, and new values 0..2 introduced in row major order.
 * values, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A210044 extends ArraySelector {

  /** Construct the sequence. */
  public A210044() {
    super(1, new ColorOrbitBlockArray(3, true, 2), 1, n -> new int[] {n + 1, n + 1});
  }
}
