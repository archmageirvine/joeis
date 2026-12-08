package irvine.oeis.a395;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A395812 Positions of records in A001822.
 * @author Gregory Morse
 */
public class A395812 extends Sequence1 {

  /** Construct the sequence. */
  public A395812() {
    super();
  }

  private static final class Profile {
    private final Z mNumber;
    private final int[] mOne;
    private final int[] mTwo;

    private Profile(final Z number, final int[] one, final int[] two) {
      mNumber = number;
      mOne = one;
      mTwo = two;
    }

    private Z count() {
      Z tau = Z.ONE;
      for (final int e : mOne) {
        tau = tau.multiply(e + 1);
      }
      final Z same = tau;
      boolean odd = false;
      for (final int e : mTwo) {
        tau = tau.multiply(e + 1);
        odd |= (e & 1) != 0;
      }
      return odd ? tau.divide2() : tau.subtract(same).divide2();
    }
  }

  private final Fast mPrime = new Fast();
  private final List<Z> mOne = new ArrayList<>();
  private final List<Z> mTwo = new ArrayList<>();
  private final PriorityQueue<Profile> mQueue = new PriorityQueue<>(Comparator.comparing(p -> p.mNumber));
  private final Set<Z> mPending = new HashSet<>();
  private Z mP = Z.THREE;
  private Z mRecord = Z.NEG_ONE;
  {
    mTwo.add(Z.TWO);
    mQueue.add(new Profile(Z.ONE, new int[0], new int[0]));
    mPending.add(Z.ONE);
  }

  private Z prime(final boolean one, final int k) {
    final List<Z> primes = one ? mOne : mTwo;
    while (primes.size() <= k) {
      mP = mPrime.nextPrime(mP);
      (mP.mod(3) == 1 ? mOne : mTwo).add(mP);
    }
    return primes.get(k);
  }

  private void expand(final Profile state, final boolean one) {
    final int[] e = one ? state.mOne : state.mTwo;
    for (int k = 0; k <= e.length; ++k) {
      if (k == 0 || k == e.length || e[k] < e[k - 1]) {
        final Z n = state.mNumber.multiply(prime(one, k));
        if (mPending.add(n)) {
          final int[] next = Arrays.copyOf(e, Math.max(k + 1, e.length));
          ++next[k];
          mQueue.add(one ? new Profile(n, next, state.mTwo) : new Profile(n, state.mOne, next));
        }
      }
    }
  }

  @Override
  public Z next() {
    while (true) {
      // Removing factors of 3 preserves the count. Within each residue
      // class, assigning larger exponents to smaller primes minimizes n.
      final Profile state = mQueue.remove();
      mPending.remove(state.mNumber);
      expand(state, true);
      expand(state, false);
      final Z count = state.count();
      if (count.compareTo(mRecord) > 0) {
        mRecord = count;
        return state.mNumber;
      }
    }
  }
}
