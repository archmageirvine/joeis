package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209966 Number of (n+1)X6 0..3 arrays containing all values 0..3 with every 2X2 subblock having one or two distinct values, and new values 0..3 introduced in row major order.
 * distinct values, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A209966 extends ArraySelector {

  /** Construct the sequence. */
  public A209966() {
    super(1, new ColorOrbitBlockArray(4, true, 1, 2), 1, n -> new int[] {n + 1, 6});
  }
}
