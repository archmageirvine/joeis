package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A248809 Triangular array: row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A248809 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A248809() {
    super(0, 0, n -> 0, 1, n -> Z.valueOf(n + 1L), n -> Z.valueOf(0));
  }
}
