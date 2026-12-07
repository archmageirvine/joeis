package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113082 Main diagonal of square table A113081; also, a(n) equals the n-th term in column 0 of the matrix n-th power of triangle A113084.
 * power of triangle A113084.
 * @author Gregory Morse
 */
public class A113082 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113082() {
    super(0, new A113084(), 0, 0);
  }
}
