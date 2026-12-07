package irvine.oeis.a113;

import irvine.oeis.triangle.ShiftedMatrixPowerTriangle;

/**
 * A113370 Triangle P, read by rows, such that P^3 transforms column k of P into column k+1 of P, so that column k of P equals column 0 of P^(3*k+1), where P^3 denotes the matrix cube of P.
 * @author Gregory Morse
 */
public class A113370 extends ShiftedMatrixPowerTriangle {

  /** Construct the sequence. */
  public A113370() {
    super(3, 1);
  }
}
