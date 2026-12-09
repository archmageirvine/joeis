package irvine.oeis.a250;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.LambdaSequence;

/**
 * A250095 Positive integers k such that the numerator of the harmonic mean of the proper divisors of k is equal to k.
 * k.
 * @author Gregory Morse
 */
public class A250095 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A250095() {
    super(1, 2, new LambdaSequence(2, A250095::accepts), Z::isOne);
  }

  private static Z accepts(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z count = fs.sigma0().subtract(1);
    return count.signum() > 0 && new Q(count.multiply(n), fs.sigma().subtract(1)).num().equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO;
  }
}
