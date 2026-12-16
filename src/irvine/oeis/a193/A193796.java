package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFusion;

/**
 * A193796 Triangular array:  the fusion of polynomial sequences P and Q given by p(n,x)=(2x+3)^n and q(n,x)=1+x^n.
 * @author Gregory Morse
 */
public class A193796 extends PolynomialFusion {

  /** Construct the sequence. */
  public A193796() {
    super((n, k) -> Binomial.binomial(n, k).multiply(Z.valueOf(2).pow(k.intValue())).multiply(Z.valueOf(3).pow(n - k)), (n, k) -> k == 0 || k.equals(n) ? Z.ONE : Z.ZERO);
  }
}
