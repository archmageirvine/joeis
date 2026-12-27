package irvine.oeis.a161;

import java.util.HashMap;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.util.Permutation;

/**
 * A161401 Numbers n such that the count of primes among the permutations of the digits of n is greater than 1.
 * @author Gregory Morse
 */
public class A161401 extends Sequence1 {

  private final HashMap<Z, Integer> mCounts = new HashMap<>();
  private final Fast mPrime = new Fast();
  private final int mTarget;
  private final boolean mComposite;
  private long mN = 0;

  protected A161401(final int target, final boolean composite) {
    mTarget = target;
    mComposite = composite;
  }

  /** Construct the sequence. */
  public A161401() {
    this(2, false);
  }

  private int count(final Z digits) {
    final Permutation perm = Permutation.permuter(digits);
    int count = 0;
    int[] p;
    while ((p = perm.next()) != null) {
      final Z t = Permutation.permToZ(p);
      if (t.bitLength() < Long.SIZE ? mPrime.isPrime(t.longValue()) : t.isProbablePrime()) {
        if (++count > mTarget) {
          break;
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    while (true) {
      // Numbers divisible by 3 cannot yield two distinct prime permutations.
      if (++mN % 3 != 0 && (!mComposite || !mPrime.isPrime(mN))) {
        final int count = mCounts.computeIfAbsent(Functions.DIGIT_SORT_DESCENDING.z(mN), this::count);
        if (mComposite ? count == mTarget : count >= mTarget) {
          return Z.valueOf(mN);
        }
      }
    }
  }
}
