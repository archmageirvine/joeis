package irvine.oeis.a193;

import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193963 Triangular array:  the self-fusion of (p(n,x)), where p(n,x)=sum{((k+1)^2)*x^k  :  0&lt;=k&lt;=n}.
 * @author Gregory Morse
 */
public class A193963 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193963() {
    super((n, k) -> Z.valueOf(k + 1).square());
  }
}
