package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135885 Triangle Q, read by rows, where column k of Q equals column 0 of Q^(k+1) and Q is equal to the matrix square of integer triangle P = A135880 such that column 0 of Q equals column 0 of P shift left.
 * @author Gregory Morse
 */
public class A135885 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135885() {
    super(new A135880(), 2);
  }
}
