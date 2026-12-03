package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113094 Offset diagonal of square table A113092, a(n) = T(n-1,n).
 * @author Gregory Morse
 */
public class A113094 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113094() {
    super(1, new A113095(), 0, 1);
  }
}
