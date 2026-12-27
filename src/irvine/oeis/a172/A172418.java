package irvine.oeis.a172;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A172418 Numbers k that have measure of smoothness J larger than 3, where J = log(k)/log(rad(k)) and rad(k) is the product of the distinct prime divisors of k (A007947).
 * @author Gregory Morse
 */
public class A172418 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final TreeSet<Z> mPending = new TreeSet<>();
  private final int mPower;
  private Z mLimit = Z.ONE;

  protected A172418(final int power) {
    mPower = power;
  }

  /** Construct the sequence. */
  public A172418() {
    this(3);
  }

  // Enumerate prime powers in increasing prime order, pruning by rad(k)^power.
  private void search(final Z k, final Z bound, final long prev, final Z lo) {
    for (long p = mPrime.nextPrime(prev); ; p = mPrime.nextPrime(p)) {
      final Z b = bound.multiply(Z.valueOf(p).pow(mPower));
      if (b.compareTo(mLimit) >= 0) {
        return;
      }
      for (Z t = k.multiply(p); t.compareTo(mLimit) < 0; t = t.multiply(p)) {
        if (t.compareTo(lo) >= 0 && t.compareTo(b) > 0) {
          mPending.add(t);
        }
        search(t, b, p, lo);
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty()) {
      final Z lo = mLimit;
      mLimit = mLimit.multiply2();
      search(Z.ONE, Z.ONE, 1, lo);
    }
    return mPending.pollFirst();
  }
}
