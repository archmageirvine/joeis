package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209894 Number of (n+1)X6 0..2 arrays with every 2X2 subblock having two distinct values, and new values 0..2 introduced in row major order.
 * introduced in row major order.
 * @author Gregory Morse
 */
public class A209894 extends ArraySelector {

  /** Construct the sequence. */
  public A209894() {
    super(1, new ColorOrbitBlockArray(3, false, 2), 1, n -> new int[] {n + 1, 6});
  }
}
