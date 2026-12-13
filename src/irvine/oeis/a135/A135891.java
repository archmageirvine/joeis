package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135891
 * @author Gregory Morse
 */
public class A135891 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135891() {
    super(new A135880(), 4);
  }
}
