package irvine.oeis.a193;

import irvine.math.z.Binomial;

import irvine.math.z.Z;
import irvine.oeis.gf.CompositionEquation;
import java.util.ArrayList;
import java.util.List;

/**
 * A193341 E.g.f. satisfies: A(A(x)) = x*exp(A(x)), where A(x) = Sum_{n&gt;=1} a(n)*x^n/(n!*2^(n-1)).
 * @author Gregory Morse
 */
public class A193341 extends CompositionEquation {

  private final List<Z> mExp = new ArrayList<>(List.of(Z.ONE));

  @Override
  protected Z determine(final int n) {
    // U(x) = A(2*x)/2, so U(U(x)) = x*exp(2*U(x)).
    // Exponential coefficients of exp(2*U(x)) follow by differentiation.
    Z e = Z.ZERO;
    for (int k = 1; k < n; ++k) {
      e = e.add(Binomial.binomial(n - 2, k - 1).multiply(coefficient(1, k)).multiply(mExp.get(n - 1 - k)));
    }
    e = e.multiply2();
    mExp.add(e);
    return e.multiply(n).subtract(coefficient(2, n)).divide2();
  }

  /** Construct the sequence. */
  public A193341() {
    super(1, 1, 1, 2, true, 1);
  }
}
