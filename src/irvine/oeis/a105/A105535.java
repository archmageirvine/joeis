package irvine.oeis.a105;

import irvine.oeis.triangle.FlattenedPowerTriangle;

/**
 * A105535 Triangular matrix T, read by rows, where diagonal n equals T^(n+1) when flattened (as read by rows), for n&gt;=0.
 * n&gt;=0.
 * @author Gregory Morse
 */
public class A105535 extends FlattenedPowerTriangle {

  /** Construct the sequence. */
  public A105535() {
    super(false);
  }
}
