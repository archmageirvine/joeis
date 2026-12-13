package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135888 Triangle, read by rows, equal to the matrix cube of triangle P = A135880.
 * @author Gregory Morse
 */
public class A135888 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135888() {
    super(new A135880(), 3);
  }
}
