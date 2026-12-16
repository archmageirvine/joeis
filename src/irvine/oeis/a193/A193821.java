package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193821 Triangular array:  the fusion of polynomial sequences P and Q given by p(n,x)=(x+2)^n and q(n,x)=x^n+x^(n-1)+...+x+1.
 * @author Gregory Morse
 */
public class A193821 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193821() {
    super((n, k) -> Binomial.binomial(n, k).multiply(Z.valueOf(2).pow(n - k)), (n, k) -> Z.ONE);
  }
}
