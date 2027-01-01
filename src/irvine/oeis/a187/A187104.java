package irvine.oeis.a187;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A187104 Numbers n with property that the largest proper divisor of n is a cube.
 * @author Gregory Morse
 */
public class A187104 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final Fast mPrime = new Fast();
  private long mRoot = 2;

  @Override
  public Z next() {
    // The least prime factor of p*r^3 is p precisely when p <= lpf(r).
    while (mPending.isEmpty() || Z.valueOf(mRoot).pow(3).multiply2().compareTo(mPending.first()) <= 0) {
      final long limit = Functions.LPF.l(mRoot);
      final Z cube = Z.valueOf(mRoot++).pow(3);
      for (long p = 2; p <= limit; p = mPrime.nextPrime(p)) {
        mPending.add(cube.multiply(p));
      }
    }
    return mPending.pollFirst();
  }
}
