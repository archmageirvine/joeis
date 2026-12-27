package irvine.oeis.a344;

import irvine.math.z.Z;

/**
 * A344910 T(n, k) = denominator([x^k] [z^n] ((1 - i*z)/(1 + i*z))^(i*x)*(1 + z^2)^(-3/4)). Denominators of the coefficients of the symmetric Meixner-Pollaczek polynomials P^(3/4)_{n}(x, Pi/2). Triangle read by rows, T(n, k) for 0 &lt;= k &lt;= n.
 * @author Gregory Morse
 */
public class A344910 extends A344909 {

  @Override
  public Z next() {
    return nextQ().den();
  }

  /** Construct the sequence. */
  public A344910() {
    super();
  }
}
