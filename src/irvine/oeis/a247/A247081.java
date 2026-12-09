package irvine.oeis.a247;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.LambdaSequence;

/**
 * A247081 Positive integers k such that the numerator of the harmonic mean of the nontrivial divisors of k is equal to k.
 * to k.
 * @author Gregory Morse
 */
public class A247081 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A247081() {
    super(1, 2, new LambdaSequence(2, A247081::accepts), Z::isOne);
  }

  private static Z accepts(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z count = fs.sigma0().subtract(2);
    return count.signum() > 0 && new Q(count.multiply(n), fs.sigma().subtract(n).subtract(1)).num().equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO;
  }
}
