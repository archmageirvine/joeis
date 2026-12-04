package irvine.oeis.a105;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A105542 Matrix square of triangle A105540 and, in this flattened form as read by rows, also equals column 1 of A105540.
 * A105540.
 * @author Gregory Morse
 */
public class A105542 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105542() {
    super(new A105540(), 2);
  }
}
