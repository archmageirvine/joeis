package irvine.oeis.a127;

import irvine.oeis.a051.A051731;
import irvine.oeis.triangle.Triangle;
import irvine.oeis.triangle.UnitMatrixPowerTriangle;

/**
 * A127172 Triangle read by rows: A051731^3 as an infinite lower triangular matrix.
 * @author Gregory Morse
 */
public class A127172 extends UnitMatrixPowerTriangle {

  /** Construct the sequence. */
  public A127172() {
    super(Triangle.asTriangle(new A051731()), 3);
    setOffset(1);
  }
}
