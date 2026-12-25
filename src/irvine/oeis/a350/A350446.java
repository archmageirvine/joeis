package irvine.oeis.a350;

import irvine.oeis.triangle.EndofunctionCycleTriangle;

/**
 * A350446 Number T(n,k) of endofunctions on [n] with exactly k cycles of length larger than 1; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=floor(n/2), read by rows.
 * @author Gregory Morse
 */
public class A350446 extends EndofunctionCycleTriangle {

  /** Construct the sequence. */
  public A350446() {
    super(false);
  }
}
