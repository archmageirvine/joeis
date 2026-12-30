package irvine.oeis.a378;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A378006 Square table read by descending antidiagonals: the k-th column has Dirichlet g.f. Product_{chi} L(chi,s), where chi runs through all Dirichlet characters modulo k.
 * @author Gregory Morse
 */
public class A378006 extends LambdaTriangle {

  static Z coefficient(final long n, final long k) {
    if (k == 1) {
      return Z.ONE;
    }
    if (n % k != 1) {
      return Z.ZERO;
    }
    final long phi = Functions.PHI.l(k);
    final FactorSequence fs = Jaguar.factor(n);
    Z res = Z.ONE;
    for (final Z p : fs.toZArray()) {
      // The local factor is (1 - x^d)^(-phi(k)/d).
      final long d = Functions.ORDER.l(k, p.longValueExact());
      final int e = fs.getExponent(p);
      if (e % d != 0) {
        return Z.ZERO;
      }
      res = res.multiply(Binomial.binomial(phi / d + e / d - 1, e / d));
    }
    return res;
  }

  /** Construct the sequence. */
  public A378006() {
    super(1, (n, k) -> coefficient(k + 1L, n - k + 1L));
  }
}
