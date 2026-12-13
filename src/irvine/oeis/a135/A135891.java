package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135891 Triangle, read by rows, equal to P^4, where triangle P = A135880; also equals Q^2, where triangle Q = P^2 = A135885.
 * @author Gregory Morse
 */
public class A135891 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135891() {
    super(new A135880(), 4);
  }
}
