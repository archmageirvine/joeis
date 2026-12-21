package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249074 Triangular array read by rows: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249074 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249074() {
    super(0, 0, n -> 0, 1, n -> Z.valueOf(2L * (n + 1L)), n -> Z.valueOf(0));
  }
}
