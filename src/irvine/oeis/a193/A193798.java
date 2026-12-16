package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193798 Triangular array:  the fusion of polynomial sequences P and Q given by p(n,x)=(3x+2)^n and q(n,x)=1+x^n.
 * @author Gregory Morse
 */
public class A193798 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193798() {
    super((n, k) -> Binomial.binomial(n, k).multiply(Z.valueOf(3).pow(k.intValue())).multiply(Z.valueOf(2).pow(n - k)), (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Z.ZERO);
  }
}
