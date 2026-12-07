package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113094 Diagonal of square table A113092; also, a(n) equals the n-th term in column 0 of the matrix (n+1)-th power of triangle A113095.
 * @author Gregory Morse
 */
public class A113094 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113094() {
    super(1, new A113095(), 0, 1);
  }
}
