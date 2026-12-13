package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135893 Triangle, read by rows, equal to P^6, where triangle P = A135880; also equals Q^3 where Q = P^2 = A135885.
 * @author Gregory Morse
 */
public class A135893 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135893() {
    super(new A135880(), 6);
  }
}
