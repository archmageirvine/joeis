package irvine.oeis.a324;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324697 Lexicographically earliest sequence of positive integers &gt; 1 that are prime or whose prime indices already belong to the sequence.
 * @author Gregory Morse
 */
public class A324697 extends Sequence1 {

  private final Set<Long> mSeen = new HashSet<>();
  private final boolean mPrimes;
  private final int mShift;
  private long mN;

  /**
   * Construct the sequence.
   * @param start initial term
   * @param primes include all primes
   * @param shift amount subtracted from each prime index
   */
  protected A324697(final long start, final boolean primes, final int shift) {
    mN = start;
    mPrimes = primes;
    mShift = shift;
  }

  /** Construct the sequence. */
  public A324697() {
    this(2, true, 0);
  }

  private boolean accept() {
    if (mPrimes && Z.valueOf(mN).isProbablePrime()) {
      return true;
    }
    for (final Z p : Jaguar.factor(mN).toZArray()) {
      if (!mSeen.contains(Functions.PRIME_PI.l(p) - mShift)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    if (!mSeen.isEmpty()) {
      mN = Math.max(2, mN + 1);
      while (!accept()) {
        ++mN;
      }
    }
    mSeen.add(mN);
    return Z.valueOf(mN);
  }
}
