package irvine.oeis.a135;

import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A135896
 * @author Gregory Morse
 */
public class A135896 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A135896() {
    super(new A135894(), 3);
  }
}
