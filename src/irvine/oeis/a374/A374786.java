package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A374786 Numerator of the mean infinitary abundancy index of the infinitary divisors of n.
 * @author Gregory Morse
 */
public class A374786 extends RationalLambdaSequence {

  protected A374786(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Q q = Q.ONE;
      for (final Z p : fs.toZArray()) {
        // Each set bit in the exponent gives an independent choice.
        for (int e = fs.getExponent(p); e != 0; e &= e - 1) {
          final Z t = p.pow(Integer.lowestOneBit(e)).multiply2();
          q = q.multiply(new Q(t.add(1), t));
        }
      }
      return q;
    });
  }

  /** Construct the sequence. */
  public A374786() {
    this(NUM);
  }
}
