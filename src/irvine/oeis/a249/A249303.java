package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249303 Triangular array:  row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249303 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249303() {
    super(0, 0, n -> 1, 0, n -> Z.valueOf(-1), n -> Z.valueOf(1));
  }
}
