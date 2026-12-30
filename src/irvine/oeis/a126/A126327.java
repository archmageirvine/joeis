package irvine.oeis.a126;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A126327 a(1) = 1. a(n) = smallest positive multiple of (number of earlier terms in sequence which divide n) which has yet to appear in the sequence.
 * @author Gregory Morse
 */
public class A126327 extends LeastUnusedMultipleSequence {

  private long mN = 1;

  /** Construct the sequence. */
  public A126327() {
    super(1);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    int count = 0;
    for (final Z d : Jaguar.factor(++mN).divisors()) {
      if (used(d)) {
        ++count;
      }
    }
    return multiple(Z.valueOf(count));
  }
}
