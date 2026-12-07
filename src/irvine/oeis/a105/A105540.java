package irvine.oeis.a105;

import irvine.oeis.triangle.FlattenedPowerTriangle;

/**
 * A105540 Triangular matrix T, read by rows, where column n equals T^(n+1) when flattened (as read by rows), for n&gt;=0.
 * n&gt;=0.
 * @author Gregory Morse
 */
public class A105540 extends FlattenedPowerTriangle {

  /** Construct the sequence. */
  public A105540() {
    super(true);
  }
}
