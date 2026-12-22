package irvine.oeis.a154;

import irvine.math.z.Z;
import irvine.oeis.triangle.LinearContinuantRows;

/**
 * A154982 Triangle T(n, k, m) = coefficients of p(x, n, m) where p(x,n,m) = (x+1)*p(x, n-1, m) + 2^(m+n-1) *x*p(x, n-2, m) and m=0, read by rows.
 * @author Gregory Morse
 */
public class A154982 extends LinearContinuantRows {

  /** Construct the sequence. */
  public A154982() {
    super(0, 0, n -> 1, 1, n -> Z.ZERO, n -> n < 2 ? Z.ZERO : Z.ONE.shiftLeft(n - 1));
  }
}
