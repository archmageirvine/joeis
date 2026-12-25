package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193977 Triangular array:  the fission of (p(n,x)) by (q(n,x)), where p(n,x)=x*p(n-1,x)+n+1 with p(0,x)=1, and q(n,x)=sum{(k+1)*x^k ; 0&lt;=k&lt;=n}.
 * @author Gregory Morse
 */
public class A193977 extends PolynomialFission {

  /** Construct the sequence. */
  public A193977() {
    super((n, k) -> Z.valueOf(n - k + 1L), (n, k) -> Z.valueOf(k + 1L));
  }
}
