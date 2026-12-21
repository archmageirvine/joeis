package irvine.oeis.a104;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A104988 Matrix square of triangle A104980.
 * @author Gregory Morse
 */
public class A104988 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A104988() {
    super(new A104980(), 2);
  }
}
