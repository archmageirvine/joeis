package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A374902 Numerator of the mean number of divisors of the divisors of n.
 * @author Gregory Morse
 */
public class A374902 extends RationalLambdaSequence {

  protected A374902(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Q q = Q.ONE;
      for (final Z p : fs.toZArray()) {
        q = q.multiply(new Q(fs.getExponent(p) + 2, 2));
      }
      return q;
    });
  }

  /** Construct the sequence. */
  public A374902() {
    this(NUM);
  }
}
