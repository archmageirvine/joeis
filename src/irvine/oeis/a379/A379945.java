package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A379945 Irregular triangle read by rows: T(n, k) is the numerator of the harmonic mean of all positive divisors of n except the k-th of them.
 * of n except the k-th of them.
 * @author Gregory Morse
 */
public class A379945 extends AbstractSequence {

  /** Construct the sequence. */
  public A379945() {
    super(2);
  }

  private long mN = 1;
  private Z[] mDivisors = {};
  private int mK = 0;
  private Z mSum;
  private Z mNumerator;

  protected Z select(final Q mean) {
    return mean.num();
  }

  @Override
  public Z next() {
    if (mK == mDivisors.length) {
      final FactorSequence fs = Jaguar.factor(++mN);
      mDivisors = fs.divisorsSorted();
      mK = 0;
      mSum = fs.sigma();
      mNumerator = Z.valueOf(mN).multiply(mDivisors.length - 1);
    }
    final Z removed = Z.valueOf(mN).divide(mDivisors[mK++]);
    return select(new Q(mNumerator, mSum.subtract(removed)));
  }
}
