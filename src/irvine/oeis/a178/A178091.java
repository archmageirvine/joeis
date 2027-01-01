package irvine.oeis.a178;

import java.util.HashMap;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A178091 Emirps whose digital sums are also emirps.
 * @author Gregory Morse
 */
public class A178091 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Map<Z, Boolean> mEmirp = new HashMap<>();
  private Z mP = Z.ONE;
  private Z mScale = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      mP = mPrime.nextPrime(mP);
      if (mP.compareTo(mScale.multiply(10)) >= 0) {
        mScale = mScale.multiply(10);
      }
      // A reversal ending in an even digit or 5 cannot be prime.
      final int first = mP.divide(mScale).intValue();
      if ((first & 1) == 0 || first == 5) {
        mP = mScale.multiply(first + 1);
        continue;
      }
      if (mEmirp.computeIfAbsent(Functions.DIGIT_SUM.z(mP), Predicates.EMIRP::is)) {
        final Z reverse = Functions.REVERSE.z(mP);
        if (!reverse.equals(mP) && mPrime.isPrime(reverse)) {
          return mP;
        }
      }
    }
  }
}
