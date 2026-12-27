package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A374777 Numerator of the mean abundancy index of the divisors of n.
 * @author Gregory Morse
 */
public class A374777 extends RationalLambdaSequence {

  protected A374777(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Q q = Q.ONE;
      for (final Z p : fs.toZArray()) {
        final int e = fs.getExponent(p);
        // Average of sigma(p^k)/p^k for 0 <= k <= e.
        Z s = Z.ZERO;
        for (int j = 0; j <= e; ++j) {
          s = s.multiply(p).add(e + 1 - j);
        }
        q = q.multiply(new Q(s, p.pow(e).multiply(e + 1)));
      }
      return q;
    });
  }

  /** Construct the sequence. */
  public A374777() {
    this(NUM);
  }
}
