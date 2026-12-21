package irvine.oeis;

import java.util.function.Function;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Maximum weighted sum of runs over permutations of the prime factors.
 * @author Gregory Morse
 */
public class PrimeFactorRuns extends AbstractSequence {

  private final Function<Z, Z> mWeight;
  private final boolean mLoss;
  private Z mN;

  /**
   * Construct the sequence.
   * @param offset first number to factor
   * @param weight positive weight of a run of the given prime
   * @param loss return the weight lost by compression instead of the maximum
   */
  protected PrimeFactorRuns(final int offset, final Function<Z, Z> weight, final boolean loss) {
    super(offset);
    mWeight = weight;
    mLoss = loss;
    mN = Z.valueOf(offset - 1);
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    final FactorSequence fs = Jaguar.factor(mN);
    Z sum = Z.ZERO;
    for (final Z p : fs.toZArray()) {
      // The other factors give at most one more gap than their number.
      // Only one prime can exceed this bound; alternate it with the others.
      final int e = fs.getExponent(p);
      final long runs = Math.min(e, fs.bigOmega() - e + 1);
      sum = sum.add(mWeight.apply(p).multiply(mLoss ? e - runs : runs));
    }
    return sum;
  }
}
