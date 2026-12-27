package irvine.oeis.a002;

import java.util.PriorityQueue;

import irvine.factor.prime.Fast;
import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A002498 Related to a highly composite sequence (A002497).
 * @author Gregory Morse
 */
public class A002498 extends Sequence1 {

  // Minimizing l(N) - rho log(N) separates over the primes. Increasing
  // an exponent costs p at first, then p^(e-1)*(p-1), for gain log(p).
  private static final class Step implements Comparable<Step> {
    private final long mPrime;
    private final Z mPower;
    private final Z mCost;
    private final CR mThreshold;

    private Step(final long p, final Z previous) {
      mPrime = p;
      // The first two increments at 2 tie, so take both at once.
      mPower = previous.isZero() ? Z.valueOf(p == 2 ? 4 : p) : previous.multiply(p);
      mCost = mPower.subtract(previous);
      mThreshold = CR.valueOf(mCost).divide(CR.valueOf(previous.isZero() ? mPower : Z.valueOf(p)).log());
    }

    @Override
    public int compareTo(final Step other) {
      return this == other ? 0 : mThreshold.compareTo(other.mThreshold);
    }
  }

  private final Fast mPrime = new Fast();
  private long mP = 1;
  private final PriorityQueue<Step> mQueue = new PriorityQueue<>();
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    // p/log(p) increases for p >= 3, but 3 precedes 2.
    do {
      mP = mPrime.nextPrime(mP);
      mQueue.add(new Step(mP, Z.ZERO));
    } while (mP == 2);
    final Step step = mQueue.remove();
    mQueue.add(new Step(step.mPrime, step.mPower));
    mSum = mSum.add(step.mCost);
    return mSum;
  }
}
