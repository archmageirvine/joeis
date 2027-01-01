package irvine.oeis.a392;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A392746 Squarefree k with 4 distinct prime factors such that A010846(k) = A024718(4) = 50.
 * @author Gregory Morse
 */
public class A392746 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final Fast mPrime = new Fast();
  private Z mP = Z.TWO;

  private void extend(final Z p) {
    // For p < q < r < s, the three upper bounds exclude the extra monomials.
    final Z bound = p.pow(5);
    for (Z q = mPrime.nextPrime(p); p.multiply(q.pow(3)).compareTo(bound) < 0; q = mPrime.nextPrime(q)) {
      final Z pq = p.multiply(q);
      final Z max = bound.min(q.pow(4));
      for (Z r = mPrime.nextPrime(q); pq.multiply(r.square()).compareTo(max) < 0; r = mPrime.nextPrime(r)) {
        final Z pqr = pq.multiply(r);
        final Z limit = max.min(p.multiply(r.pow(3)));
        for (Z s = mPrime.nextPrime(r); pqr.multiply(s).compareTo(limit) < 0; s = mPrime.nextPrime(s)) {
          mPending.add(pqr.multiply(s));
        }
      }
    }
  }

  @Override
  public Z next() {
    while (mPending.isEmpty() || mP.pow(4).compareTo(mPending.first()) < 0) {
      extend(mP);
      mP = mPrime.nextPrime(mP);
    }
    return mPending.pollFirst();
  }
}
