package irvine.oeis.a391;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A391141 Coreful abundant numbers (A308053) that are powerful odd exponentially odd numbers (A001694 and A376218).
 * @author Gregory Morse
 */
public class A391141 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mValues = new TreeSet<>();
  private Z mLimit = Z.ONE;

  private void search(final Z n, final Z sum, final long last, final Z limit) {
    for (long p = mPrime.nextPrime(last); ; p = mPrime.nextPrime(p)) {
      final Z square = Z.valueOf(p).square();
      Z value = n.multiply(square).multiply(p);
      if (value.compareTo(limit) > 0) {
        return;
      }
      // Start at exponent 3. Raising the exponent by two appends two
      // terms to p + ... + p^e and preserves odd multiplicity.
      final Z extra = square.add(p);
      Z local = square.multiply(p).add(extra);
      while (value.compareTo(limit) <= 0) {
        final Z sigma = sum.multiply(local);
        if (value.compareTo(mLimit) > 0 && sigma.compareTo(value.multiply2()) > 0) {
          mValues.add(value);
        }
        search(value, sigma, p, limit);
        value = value.multiply(square);
        local = local.multiply(square).add(extra);
      }
    }
  }

  @Override
  public Z next() {
    while (mValues.isEmpty()) {
      final Z limit = mLimit.shiftLeft(2);
      search(Z.ONE, Z.ONE, 2, limit);
      mLimit = limit;
    }
    return mValues.pollFirst();
  }
}
