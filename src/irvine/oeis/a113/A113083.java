package irvine.oeis.a113;

import irvine.oeis.triangle.MatrixPowerColumnDiagonal;

/**
 * A113083 Offset diagonal of square table A113081, a(n) = T(n-1,n).
 * @author Gregory Morse
 */
public class A113083 extends MatrixPowerColumnDiagonal {

  /** Construct the sequence. */
  public A113083() {
    super(1, new A113084(), 0, 1);
  }
}
