package irvine.oeis.a237;

import irvine.math.function.Functions;
import irvine.math.z.InverseSigma;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A237352 a(1)=1; for n&gt;1, a(n) is the smallest positive integer for which sigma(a(n)) is a proper multiple of sigma(a(n-1)).
 * @author Gregory Morse
 */
public class A237352 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    if (mN.isZero()) {
      mN = Z.ONE;
    } else {
      final Z s = Functions.SIGMA1.z(mN);
      Z best = null;
      Z limit = null;
      for (Z t = s.multiply2(); limit == null || t.compareTo(limit) <= 0; t = t.add(s)) {
        final Z k = InverseSigma.minInverseSigma(t, 1);
        if (k != null && k.signum() > 0 && (best == null || k.compareTo(best) < 0)) {
          best = k;
          // For m <= k, sigma(m)/m <= m/phi(m) <= P/phi(P)
          // where P is the largest primorial not exceeding k.
          Z product = Z.ONE;
          for (Z p = Z.TWO; product.multiply(p).compareTo(k) <= 0; p = Functions.NEXT_PRIME.z(p)) {
            product = product.multiply(p);
          }
          limit = k.multiply(product).divide(Functions.PHI.z(product));
        }
      }
      mN = best;
    }
    return mN;
  }
}
