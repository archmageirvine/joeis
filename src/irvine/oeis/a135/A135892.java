package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135892 Triangle, read by rows, equal to P^5, where triangle P = A135880.
 * @author Gregory Morse
 */
public class A135892 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135892() {
    super(new A135880(), 5);
  }
}
