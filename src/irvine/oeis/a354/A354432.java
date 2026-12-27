package irvine.oeis.a354;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A354432 a(n) is the numerator of the sum of the reciprocals of the nonprime divisors of n.
 * @author Gregory Morse
 */
public class A354432 extends RationalLambdaSequence {

  protected A354432(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Z s = fs.sigma();
      for (final Z p : fs.toZArray()) {
        s = s.subtract(Z.valueOf(n).divide(p));
      }
      return new Q(s, n);
    });
  }

  /** Construct the sequence. */
  public A354432() {
    this(NUM);
  }
}
