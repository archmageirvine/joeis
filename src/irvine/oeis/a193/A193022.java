package irvine.oeis.a193;

import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A193022 Numbers k that divide (omega(k)*Omega(k))^k.
 * @author Gregory Morse
 */
public class A193022 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private int mOmega = 0;

  private void search(final Z[] primes, final int start, final int distinct, final int total, final Z product) {
    if (distinct == 0) {
      if (total == 0) {
        mPending.add(product);
      }
      return;
    }
    for (int j = start; j <= primes.length - distinct; ++j) {
      Z t = product;
      for (int e = 1; e <= total - distinct + 1; ++e) {
        t = t.multiply(primes[j]);
        search(primes, j + 1, distinct - 1, total - e, t);
      }
    }
  }

  @Override
  public Z next() {
    if (mOmega == 0) {
      ++mOmega;
      return Z.ONE;
    }
    // With m prime factors and r distinct ones, each prime must divide m*r.
    while (mPending.isEmpty() || mPending.first().bitLength() > mOmega) {
      for (int r = 1; r <= mOmega; ++r) {
        search(Jaguar.factor((long) r * mOmega).toZArray(), 0, r, mOmega, Z.ONE);
      }
      ++mOmega;
    }
    return mPending.pollFirst();
  }
}
