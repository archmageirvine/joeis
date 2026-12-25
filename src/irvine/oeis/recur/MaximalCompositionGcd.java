package irvine.oeis.recur;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Maximum possible greatest common divisor of a composition with a prescribed number of parts.
 * @author Gregory Morse
 */
public class MaximalCompositionGcd extends AbstractSequence {

  private final int mParts;
  private long mN;

  /**
   * Construct the sequence.
   * @param parts number of positive parts
   */
  protected MaximalCompositionGcd(final int parts) {
    super(parts);
    mParts = parts;
    mN = parts - 1;
  }

  @Override
  public Z next() {
    final long bound = ++mN / mParts;
    Z best = Z.ONE;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      if (d.compareTo(bound) <= 0 && d.compareTo(best) > 0) {
        best = d;
      }
    }
    return best;
  }
}
