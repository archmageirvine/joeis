package irvine.oeis.a162;

import irvine.oeis.triangle.Inverse;

/**
 * A162170 Matrix inverse of A162169.
 * @author Gregory Morse
 */
public class A162170 extends Inverse {

  /** Construct the sequence. */
  public A162170() {
    super(1, new A162169());
  }
}
