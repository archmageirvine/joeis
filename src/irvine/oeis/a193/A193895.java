package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193895 Triangular array:  the fusion of (p(n,x)) by (q(n,x)), where p(n,x)=sum{(k+1)*x^(n-k) : 0&lt;=k&lt;=n} and q(n,x)=sum{(k+1)*x^k : 0&lt;=k&lt;=n}.
 * @author Gregory Morse
 */
public class A193895 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193895() {
    super((n, k) -> Z.valueOf(n - k + 1), (n, k) -> Z.valueOf(k + 1));
  }
}
