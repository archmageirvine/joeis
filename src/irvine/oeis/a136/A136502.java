package irvine.oeis.a136;

import irvine.oeis.triangle.Inverse;

/**
 * A136502 Matrix inverse of triangle A136501, read by rows.
 * @author Gregory Morse
 */
public class A136502 extends Inverse {

  /** Construct the sequence. */
  public A136502() {
    super(0, new A136501());
  }
}
