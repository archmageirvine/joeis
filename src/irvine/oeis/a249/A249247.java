package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A249247 Triangular array:  row n gives the coefficients of the polynomial p(n,x) defined in Comments.
 * @author Gregory Morse
 */
public class A249247 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A249247() {
    super(1, 1, n -> n - 1, 0, n -> Z.valueOf(0), n -> Z.valueOf(1));
  }
}
