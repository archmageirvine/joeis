package irvine.oeis.a362;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A362754 a(1) = 1, a(2) = 6; for n &gt; 2, a(n) is the smallest positive number that has not yet appeared that shares a factor with a(n-1) and also contains as a factor the smallest prime that is not a factor of a(n-1).
 * @author Gregory Morse
 */
public class A362754 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A362754() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    if (j.isOne()) {
      return Z.SIX;
    }
    final Z d = firstMissingPrime(j);
    Z best = null;
    for (final Z p : Jaguar.factor(j).toZArray()) {
      final Z t = multiple(p.multiply(d));
      best = best == null ? t : t.min(best);
    }
    return best;
  }
}
