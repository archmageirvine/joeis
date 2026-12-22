package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249130 Triangular array: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249130 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249130() {
    super(0, 0, n -> 0, 1, n -> Z.valueOf(2 * ((n + 1L) / 2)), n -> Z.valueOf(0));
  }
}
