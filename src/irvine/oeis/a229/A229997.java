package irvine.oeis.a229;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A229997 Numerator of  d(k)/d(1) + d(k-1)/d(2) + ... + d(k)/d(1), where d(1),d(2),...,d(k) are the unitary divisors of n.
 * @author Gregory Morse
 */
public class A229997 extends RationalLambdaSequence {

  protected A229997(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Q q = Q.ONE;
      for (final Z p : fs.toZArray()) {
        final Z t = p.pow(fs.getExponent(p));
        q = q.multiply(new Q(t.square().add(1), t));
      }
      return q;
    });
  }

  /** Construct the sequence. */
  public A229997() {
    this(NUM);
  }
}
