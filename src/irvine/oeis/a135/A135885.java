package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135885
 * @author Gregory Morse
 */
public class A135885 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135885() {
    super(new A135880(), 2);
  }
}
