package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113083 Diagonal of square table A113081; also, a(n) equals the n-th term in column 0 of the matrix (n+1)-th power of triangle A113084.
 * @author Gregory Morse
 */
public class A113083 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113083() {
    super(1, new A113084(), 0, 1);
  }
}
