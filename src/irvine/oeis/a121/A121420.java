package irvine.oeis.a121;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A121420 Matrix cube of triangle A121412.
 * @author Gregory Morse
 */
public class A121420 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A121420() {
    super(new A121412(), 3);
  }
}
