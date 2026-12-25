package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193971 Triangular array:  the fission of (p(n,x)) by (q(n,x)), where p(n,x)=x*p(n-1,x)+n+1 with p(0,x)=1, and q(n,x)=(x+1)^n.
 * @author Gregory Morse
 */
public class A193971 extends PolynomialFission {

  /** Construct the sequence. */
  public A193971() {
    super((n, k) -> Z.valueOf(n - k + 1L), (n, k) -> Binomial.binomial(n, k));
  }
}
