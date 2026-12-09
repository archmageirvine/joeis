package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209840 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having one or two distinct values, and new values 0..3 introduced in row major order.
 * values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209840 extends ArraySelector {

  /** Construct the sequence. */
  public A209840() {
    super(1, new ColorOrbitBlockArray(4, false, 1, 2), 1, n -> new int[] {n + 1, n + 1});
  }
}
