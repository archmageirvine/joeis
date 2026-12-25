package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.PolynomialFission;

/**
 * A193850 Triangular array:  the fission of ((x+2)^n) by (q(n,x)) given by q(n,x)=x^n+x^(n-1)+...+x+1.
 * @author Gregory Morse
 */
public class A193850 extends PolynomialFission {

  /** Construct the sequence. */
  public A193850() {
    super((n, k) -> Binomial.binomial(n, k).shiftLeft(n - k), (n, k) -> Z.ONE);
  }
}
