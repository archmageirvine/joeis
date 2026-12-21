package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249253 Triangular array:  row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249253 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249253() {
    super(0, 0, n -> n + 2, 0, n -> Z.valueOf(0), n -> Z.valueOf(1));
  }
}
