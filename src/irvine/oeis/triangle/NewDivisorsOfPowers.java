package irvine.oeis.triangle;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Sorted divisors of successive powers not appearing in earlier rows.
 * @author Gregory Morse
 */
public class NewDivisorsOfPowers extends Sequence0 {
  private final FactorSequence mBaseFactors;
  private final Z[] mPrimes;
  private final Z mBase;
  private Z mPrevious = Z.ONE;
  private int mN = 0;
  private Iterator<Z> mRow = Collections.singleton(Z.ONE).iterator();

  /**
   * Construct the triangle.
   * @param base base greater than one
   */
  protected NewDivisorsOfPowers(final long base) {
    mBase = Z.valueOf(base);
    mBaseFactors = Jaguar.factor(base);
    mPrimes = mBaseFactors.toZArray();
  }

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final FactorSequence factors = new FactorSequence();
      ++mN;
      for (final Z p : mPrimes) {
        factors.add(p, FactorSequence.PRIME, Math.multiplyExact(mN, mBaseFactors.getExponent(p)));
      }
      final Z previous = mPrevious;
      mRow = Arrays.stream(factors.divisorsSorted()).filter(d -> !previous.mod(d).isZero()).iterator();
      mPrevious = previous.multiply(mBase);
    }
    return mRow.next();
  }
}
