package irvine.oeis.a146;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A146899 An additive term polynomial as a stand-alone polynomial: t(n,m) = binomial(n, m)/2 if binomial(n, m) is even, binomial(n, m) + 1 otherwise; p(x,n) = (Sum_{m=1..n-1} t(n, m)*x^m*(1 + x^(n - 2*m)))/(2*x).
 * @author Gregory Morse
 */
public class A146899 extends LambdaTriangle {

  static Z weight(final int n, final int k) {
    final Z c = Binomial.binomial(n, k);
    return c.isEven() ? c.divide2() : c.add(1);
  }

  /** Construct the sequence. */
  public A146899() {
    super(2, 2, 1, A146899::weight);
  }
}
