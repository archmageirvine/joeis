package irvine.oeis.a120;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120335 CRF(13): consecutive refactorable numbers (rf, rf-1 are refactorable) such that 13 is the smallest prime divisor of rf.
 * @author Georg Fischer
 */
public class A120335 extends Sequence1 {

  private static final int LEAST = 13;
  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private Z mLimit = Z.ONE;

  private boolean accept(final Z root) {
    // Split the predecessor at the square root. The factors share only 2.
    final Z a = root.subtract(1);
    final Z b = root.add(1);
    final int i = a.getLowestSetBit();
    final int j = b.getLowestSetBit();
    if (!a.multiply(b).mod(Z.valueOf(i + j + 1)).isZero()) {
      return false;
    }
    final Z t = Functions.SIGMA0.z(a.shiftRight(i)).multiply(Functions.SIGMA0.z(b.shiftRight(j))).multiply(i + j + 1);
    return a.multiply(b).mod(t).isZero();
  }

  private void search(final Z root, final Z tau, final long p, final Z lower) {
    // Each exponent e has e+1 dividing the number, so e is even and at least 12.
    for (long q = p; ; q = mPrime.nextPrime(q)) {
      final Z prime = Z.valueOf(q);
      Z r = root.multiply(prime.pow((LEAST - 1) / 2));
      if (r.compareTo(mLimit) >= 0) {
        return;
      }
      for (long e = LEAST - 1; r.compareTo(mLimit) < 0; e += 2, r = r.multiply(q)) {
        final Z t = tau.multiply(e + 1);
        if (r.compareTo(lower) >= 0 && r.square().mod(t).isZero() && accept(r)) {
          mPending.add(r.square());
        }
        search(r, t, mPrime.nextPrime(q), lower);
      }
      if (p == LEAST) {
        return; // The first prime is compulsory
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      final Z lower = mLimit;
      mLimit = mLimit.multiply(10);
      search(Z.ONE, Z.ONE, LEAST, lower);
    }
    return mPending.pollFirst();
  }
}
