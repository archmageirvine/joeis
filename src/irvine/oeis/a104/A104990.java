package irvine.oeis.a104;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A104990 Matrix cube of triangle A104980.
 * @author Gregory Morse
 */
public class A104990 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A104990() {
    super(new A104980(), 3);
  }
}
