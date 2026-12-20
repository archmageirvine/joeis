package irvine.oeis.a081;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;
import irvine.oeis.prime.LargePrimePredicate;

/**
 * A081208 Smallest prime which begins with all the n-digit primes.
 * @author Georg Fischer
 */
public class A081208 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final LargePrimePredicate mTest = new LargePrimePredicate();
  private Z mP = mPrimes.next();
  private Z mLimit = Z.ONE;

  @Override
  public Z next() {
    mLimit = mLimit.multiply(10);
    final StringBuilder sb = new StringBuilder();
    while (mP.compareTo(mLimit) < 0) {
      sb.append(mP);
      mP = mPrimes.next();
    }
    // Search successive suffix lengths, including suffixes with leading zeros.
    final Z prefix = new Z(sb);
    if (mTest.test(prefix)) {
      return prefix;
    }
    for (Z scale = Z.TEN; ; scale = scale.multiply(10)) {
      final Z start = prefix.multiply(scale);
      final Z end = start.add(scale);
      for (Z t = start.add(1); t.compareTo(end) < 0; t = t.add(2)) {
        if (mTest.test(t)) {
          return t;
        }
      }
    }
  }
}
