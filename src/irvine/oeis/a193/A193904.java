package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193904 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=x*p(n-1,x)+2^n with p(0,x)=1, and q(n,x)=2x*q(n-1,x)+1 with q(0,x)=1.
 * @author Gregory Morse
 */
public class A193904 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193904() {
    super((n, k) -> Z.ONE.shiftLeft(n - k), (n, k) -> Z.ONE.shiftLeft(k));
  }
}
