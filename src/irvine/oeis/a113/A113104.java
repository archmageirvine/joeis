package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113104 Main diagonal of square table A113103; also, a(n) equals the n-th term in column 0 of the matrix n-th power of triangle A113106.
 * @author Gregory Morse
 */
public class A113104 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113104() {
    super(0, new A113106(), 0, 0);
  }
}
