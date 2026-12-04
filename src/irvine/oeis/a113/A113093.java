package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113093 Main diagonal of square table A113092; also, a(n) equals the n-th term in column 0 of the matrix n-th power of triangle A113095.
 * power of triangle A113095.
 * @author Gregory Morse
 */
public class A113093 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113093() {
    super(0, new A113095(), 0, 0);
  }
}
