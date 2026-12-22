package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249100 Triangular array read by rows: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249100 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249100() {
    super(0, 0, n -> 0, 1, n -> Z.valueOf(2L * n + 1), n -> Z.valueOf(0));
  }
}
