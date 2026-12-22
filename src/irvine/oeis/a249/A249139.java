package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249139 Triangular array read by rows: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249139 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249139() {
    super(0, 0, n -> 1, 0, n -> Z.valueOf(2), n -> Z.valueOf(1));
  }
}
