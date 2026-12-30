package irvine.oeis.a178;

import java.util.ArrayList;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A178670 Number of ways to express prime(n) as (prime(n+k) + prime(n-k))/2.
 * @author Gregory Morse
 */
public class A178670 extends Sequence1 {

  private final ArrayList<Long> mPrimes = new ArrayList<>();
  private int mN = 0;

  @Override
  public Z next() {
    ++mN;
    while (mPrimes.size() < 2 * mN - 1) {
      mPrimes.add(Functions.PRIME.l(mPrimes.size() + 1));
    }
    final long target = 2 * mPrimes.get(mN - 1);
    long count = 0;
    for (int k = 1; k < mN; ++k) {
      if (mPrimes.get(mN - 1 - k) + mPrimes.get(mN - 1 + k) == target) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
