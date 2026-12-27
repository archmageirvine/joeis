package irvine.oeis.a127;

import irvine.factor.factor.Jaguar;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.RationalLambdaSequence;

/**
 * A127611 a(n) = numerator of the continued fraction which has the positive divisors of n as its terms.
 * @author Gregory Morse
 */
public class A127611 extends RationalLambdaSequence {

  protected A127611(final long part, final boolean reverse) {
    super(1, part, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Q v = new Q(d[reverse ? 0 : d.length - 1]);
      for (int i = 1; i < d.length; ++i) {
        v = v.reciprocal().add(d[reverse ? i : d.length - 1 - i]);
      }
      return v;
    });
  }

  /** Construct the sequence. */
  public A127611() {
    this(NUM, false);
  }
}
