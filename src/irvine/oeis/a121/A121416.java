package irvine.oeis.a121;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A121416 Matrix square of triangle A121412.
 * @author Gregory Morse
 */
public class A121416 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A121416() {
    super(new A121412(), 2);
  }
}
