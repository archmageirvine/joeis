package irvine.oeis.a403;

import java.util.BitSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A403343 allocated for Shourya Sharma.
 * @author Sean A. Irvine
 */
public class A403343 extends Sequence1 {

  // too slow to be useful
  // todo: OEIS defines this only for n>=3, pending response from submitter

  private long mPrime = 1;
  private int mBest = 0;

  private void search(final BitSet remaining, final int n, final int p) {
    if (remaining.isEmpty()) {
      mBest = 0;
      return;
    }
    if (p > n) {
      mBest = Math.min(mBest, remaining.cardinality());
      return;
    }

    // Try all pairs of distinct residue classes modulo p.
    for (int a = 0; a < p; ++a) {
      final BitSet nexta = (BitSet) remaining.clone();
      // Remove residue class a.
      for (long x = a == 0 ? p : a; x <= (long) n * n; x += p) {
        nexta.clear((int) x);
      }
      for (int b = a + 1; b < p; ++b) {
        final BitSet next = (BitSet) nexta.clone();
        // Remove residue class b.
        for (long x = b == 0 ? p : b; x <= (long) n * n; x += p) {
          next.clear((int) x);
        }
        search(next, n, Functions.NEXT_PRIME.i(p));
        if (mBest == 0) {
          return;
        }
      }
    }
  }

  @Override
  public Z next() {
    mPrime = Functions.NEXT_PRIME.i(mPrime);
    final int q = Math.toIntExact(mPrime);
    final int limit = Math.multiplyExact(q, q);
    mBest = Integer.MAX_VALUE;
    // Try removing either parity class modulo 2.
    for (int parity = 0; parity < 2; ++parity) {
      final BitSet remaining = new BitSet(limit + 1);
      for (int k = 1; k <= limit; ++k) {
        if ((k & 1) != parity) {
          remaining.set(k);
        }
      }
      search(remaining, q, 3);
    }
    return Z.valueOf(mBest);
  }
}
