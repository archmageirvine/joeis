package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249138 Triangular array read by rows: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249138 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249138() {
    super(0, 0, n -> 0, 1, n -> Z.valueOf((n + 2L) / 2), n -> Z.valueOf(0));
  }
}
