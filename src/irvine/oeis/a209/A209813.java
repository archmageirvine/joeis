package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209813 Number of (n+1)X8 0..3 arrays with every 2X2 subblock having two distinct values, and new values 0..3 introduced in row major order.
 * introduced in row major order.
 * @author Gregory Morse
 */
public class A209813 extends ArraySelector {

  /** Construct the sequence. */
  public A209813() {
    super(1, new ColorOrbitBlockArray(4, false, 2), 1, n -> new int[] {n + 1, 8});
  }
}
