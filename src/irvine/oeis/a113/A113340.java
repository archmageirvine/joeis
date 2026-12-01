package irvine.oeis.a113;

import irvine.oeis.triangle.ShiftedMatrixPowerTriangle;

/**
 * A113340 Triangle P, read by rows, such that P^2 transforms column k of P into column k+1 of P, so that column k of P equals column 0 of P^(2*k+1), where P^2 denotes the matrix square of P.
 * @author Gregory Morse
 */
public class A113340 extends ShiftedMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113340() {
    super(2, 1);
  }
}
