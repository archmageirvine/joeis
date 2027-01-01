package irvine.oeis.a229;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A229290 n is in the sequence if n is prime, (n-1)/3^A007949(n-1) is a squarefree number, A007949(n-1) &lt; 3  and every prime divisor of n-1 is in the sequence.
 * @author Gregory Morse
 */
public class A229290 extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Set<Long> mAccepted = new HashSet<>();
  private final long mSeed;
  private long mP = 1;

  /**
   * Construct the sequence.
   * @param seed prime admitted as a seed and allowed twice in a predecessor
   */
  protected A229290(final long seed) {
    mSeed = seed;
  }

  /** Construct the sequence. */
  public A229290() {
    this(3);
  }

  private boolean accept(final long p) {
    if (p == 2 || p == mSeed) {
      return true;
    }
    // A second factor of 2 is forbidden for either odd seed.
    if (p % 4 != 3) {
      return false;
    }
    long m = (p - 1) / 2;
    for (long d = 3; d <= m / d; d += 2) {
      if (m % d == 0) {
        if (!mAccepted.contains(d)) {
          return false;
        }
        m /= d;
        if (d == mSeed && m % d == 0) {
          m /= d;
        }
        if (m % d == 0) {
          return false;
        }
      }
    }
    return m == 1 || mAccepted.contains(m);
  }

  @Override
  public Z next() {
    do {
      mP = mPrime.nextPrime(mP);
    } while (!accept(mP));
    mAccepted.add(mP);
    return Z.valueOf(mP);
  }
}
