package irvine.oeis.a336;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A336415 Number of divisors of n! with equal prime multiplicities.
 * @author Gregory Morse
 */
public class A336415 extends Sequence0 {

  private final FactorSequence mFactorial = new FactorSequence();
  private final Map<Integer, Integer> mCounts = new HashMap<>();
  private Z mTotal = Z.ONE;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN > 1) {
      final FactorSequence fs = Jaguar.factor(mN);
      for (final Z p : fs.toZArray()) {
        final int old = mFactorial.getExponent(p);
        for (int j = 1; j <= fs.getExponent(p); ++j) {
          // A newly available exponent e can be joined to any subset
          // of the other primes already supporting e.
          mTotal = mTotal.add(Z.ONE.shiftLeft(mCounts.merge(old + j, 1, Integer::sum) - 1));
        }
      }
      mFactorial.merge(fs);
    }
    return mTotal;
  }
}
