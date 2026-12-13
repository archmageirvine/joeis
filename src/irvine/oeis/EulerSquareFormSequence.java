package irvine.oeis;

import java.util.TreeSet;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

import irvine.factor.factor.Jaguar;
import irvine.factor.prime.Fast;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;

/**
 * Enumerate Euler candidates by their square part and eligible prime powers.
 * @author Gregory Morse
 */
public class EulerSquareFormSequence extends Sequence1 {

  private final int mMinRootFactors;
  private final boolean mNondeficient;
  private final Fast mPrimes = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private Z mHi = Z.ONE;

  /**
   * Construct the sequence.
   * @param minRootFactors minimum number of distinct primes in the square root
   * @param nondeficient whether to require sigma(n) at least twice n
   */
  protected EulerSquareFormSequence(final int minRootFactors, final boolean nondeficient) {
    mMinRootFactors = minRootFactors;
    mNondeficient = nondeficient;
  }

  /**
   * Visit special prime candidates up to the supplied bound.
   * @param r square root of the square part
   * @param fs factors of r
   * @param limit largest possible prime
   * @param action consumer of prime candidates
   */
  protected void primes(final Z r, final FactorSequence fs, final Z limit, final Consumer<Z> action) {
    for (Z p = Z.FIVE; p.compareTo(limit) <= 0; p = mPrimes.nextPrime(p)) {
      action.accept(p);
    }
  }

  /**
   * Provide an additional filter for the prime and its power.
   * @param square square part
   * @return test of the prime and prime power
   */
  protected BiPredicate<Z, Z> select(final Z square) {
    return (p, power) -> true;
  }

  private Z sigmaSquare(final FactorSequence fs) {
    Z sigma = Z.ONE;
    for (final Z q : fs.toZArray()) {
      sigma = sigma.multiply(q.pow(2 * fs.getExponent(q) + 1).subtract(1).divide(q.subtract(1)));
    }
    return sigma;
  }

  private void collect(final Z lo) {
    final Z maxRoot = mHi.divide(5).sqrt();
    for (Z r = Z.THREE; r.compareTo(maxRoot) <= 0; r = r.add(2)) {
      final Z root = r;
      final FactorSequence fs = Jaguar.factor(root);
      if (fs.omega() < mMinRootFactors) {
        continue;
      }
      final Z m = root.square();
      final Z twice = m.multiply2();
      final Z maxPower = mHi.divide(m);
      final Z smallPower = lo.subtract(1).divide(m);
      final Z sigma = mNondeficient ? sigmaSquare(fs) : Z.ONE;
      // sigma(p^e)/p^e is strictly less than p/(p-1).
      final Z limit = mNondeficient && sigma.compareTo(twice) < 0
        ? maxPower.min(twice.divide(twice.subtract(sigma))) : maxPower;
      final BiPredicate<Z, Z> keep = select(m);
      primes(root, fs, limit, p -> {
        if (p.mod(4) == 1 && !root.mod(p).isZero()) {
          final Z step = p.pow(4);
          for (Z power = p; power.compareTo(maxPower) <= 0; power = power.multiply(step)) {
            if (power.compareTo(smallPower) > 0 && (!mNondeficient
                || sigma.multiply(power.multiply(p).subtract(1).divide(p.subtract(1))).compareTo(twice.multiply(power)) >= 0)
                && keep.test(p, power)) {
              mValues.add(m.multiply(power));
            }
          }
        }
      });
    }
  }

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      final Z lo = mHi.add(1);
      mHi = mHi.multiply2();
      collect(lo);
    }
    return mValues.pollFirst();
  }
}
