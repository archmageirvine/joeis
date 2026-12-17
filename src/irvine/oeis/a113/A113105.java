package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113105 Diagonal of square table A113103; also, a(n) equals the n-th term in column 0 of the matrix (n+1)-th power of triangle A113106.
 * @author Gregory Morse
 */
public class A113105 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113105() {
    super(0, new A113106(), 0, 1);
  }
}
