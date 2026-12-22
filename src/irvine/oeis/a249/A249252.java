package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249252 Triangular array:  row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249252 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249252() {
    super(0, 0, n -> 1, 2, n -> Z.valueOf(0), n -> Z.valueOf(2));
  }
}
