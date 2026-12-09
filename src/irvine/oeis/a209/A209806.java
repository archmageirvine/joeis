package irvine.oeis.a209;

import irvine.oeis.ColorOrbitBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A209806 Number of (n+1)X(n+1) 0..3 arrays with every 2X2 subblock having two distinct values, and new values 0..3 introduced in row major order.
 * introduced in row major order.
 * @author Gregory Morse
 */
public class A209806 extends ArraySelector {

  /** Construct the sequence. */
  public A209806() {
    super(1, new ColorOrbitBlockArray(4, false, 2), 1, n -> new int[] {n + 1, n + 1});
  }
}
