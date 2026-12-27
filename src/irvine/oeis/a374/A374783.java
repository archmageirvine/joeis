package irvine.oeis.a374;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A374783 Numerator of the mean unitary abundancy index of the unitary divisors of n.
 * @author Gregory Morse
 */
public class A374783 extends RationalLambdaSequence {

  protected A374783(final long part) {
    super(1, part, n -> {
      final FactorSequence fs = Jaguar.factor(n);
      Q q = Q.ONE;
      for (final Z p : fs.toZArray()) {
        final Z t = p.pow(fs.getExponent(p)).multiply2();
        q = q.multiply(new Q(t.add(1), t));
      }
      return q;
    });
  }

  /** Construct the sequence. */
  public A374783() {
    this(NUM);
  }
}
