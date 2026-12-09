package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209968 Number of (n+1)X8 0..3 arrays containing all values 0..3 with every 2X2 subblock having one or two distinct values, and new values 0..3 introduced in row major order.
 * distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209968 extends ArraySelector {

  /** Construct the sequence. */
  public A209968() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 2), 1, n -> new int[] {n + 1, 8});
  }
}
