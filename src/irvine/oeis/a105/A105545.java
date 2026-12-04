package irvine.oeis.a105;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A105545 Matrix cube of triangle A105540 and, in this flattened form as read by rows, also equals column 2 of A105540.
 * A105540.
 * @author Gregory Morse
 */
public class A105545 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A105545() {
    super(new A105540(), 3);
  }
}
