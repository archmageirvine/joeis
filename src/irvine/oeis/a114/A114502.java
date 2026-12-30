package irvine.oeis.a114;

import irvine.oeis.triangle.MarkedPlaneTreeRows;

/**
 * A114502 Triangle read by rows: T(n,k) is number of ordered trees with n edges and having exactly k vertices all of whose children are leaves (1&lt;=k&lt;=floor(n/2) for n&gt;=2).
 * @author Gregory Morse
 */
public class A114502 extends MarkedPlaneTreeRows {

  /** Construct the sequence. */
  public A114502() {
    super(1, 1, n -> Math.max(1, n / 2), Mark.STAR);
  }
}
