package irvine.oeis.a122;

import java.util.HashMap;
import java.util.PriorityQueue;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A122540 Primes that can be written in n ways as the sum of three fourth powers.
 * @author Georg Fischer
 */
public class A122540 extends Sequence1 {

  private static final class Triple implements Comparable<Triple> {
    private final long mX;
    private final long mY;
    private final long mZ;
    private final long mSum;

    private Triple(final long x, final long y, final long z) {
      mX = x;
      mY = y;
      mZ = z;
      mSum = Math.addExact(Math.addExact(fourth(x), fourth(y)), fourth(z));
    }

    private static long fourth(final long k) {
      return Math.multiplyExact(k * k, k * k);
    }

    @Override
    public int compareTo(final Triple other) {
      return Long.compare(mSum, other.mSum);
    }
  }

  private final PriorityQueue<Triple> mQueue = new PriorityQueue<>();
  private final HashMap<Integer, Z> mFirst = new HashMap<>();
  private final Fast mPrime = new Fast();
  private int mN = 0;

  {
    mQueue.add(new Triple(0, 0, 0));
  }

  @Override
  public Z next() {
    ++mN;
    while (!mFirst.containsKey(mN)) {
      final long sum = mQueue.element().mSum;
      int count = 0;
      do {
        final Triple t = mQueue.remove();
        ++count;
        // Start each row x <= y <= z exactly once, at z = y.
        mQueue.add(new Triple(t.mX, t.mY, t.mZ + 1));
        if (t.mY == t.mZ) {
          mQueue.add(new Triple(t.mX, t.mY + 1, t.mY + 1));
          if (t.mX == t.mY) {
            mQueue.add(new Triple(t.mX + 1, t.mX + 1, t.mX + 1));
          }
        }
      } while (mQueue.element().mSum == sum);
      if (!mFirst.containsKey(count) && mPrime.isPrime(sum)) {
        mFirst.put(count, Z.valueOf(sum));
      }
    }
    return mFirst.get(mN);
  }
}
