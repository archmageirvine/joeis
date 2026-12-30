package irvine.oeis.a081;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A081833 a(n) is the smallest number that can be expressed as the product of three positive integers in n distinct ways, or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A081833 extends Sequence1 {

  private int mN = 0;
  private Z[] mLeast = new Z[1];

  // Burnside on triples: identity, three transpositions and two 3-cycles.
  private void search(final int k, final int limit, final Z m, final long id, final long swap, final int cycle) {
    final long n = (id + 3 * swap + 2 * cycle) / 6;
    if (n < mLeast.length && (mLeast[(int) n] == null || m.compareTo(mLeast[(int) n]) < 0)) {
      mLeast[(int) n] = m;
    }
    // The least representative has nonincreasing exponents on consecutive primes.
    final Z p = Functions.PRIME.z(k);
    Z t = m;
    for (int e = 1; e <= limit; ++e) {
      final long ordered = id * (e + 1) * (e + 2) / 2;
      if (ordered >= 6L * mLeast.length) {
        break;
      }
      t = t.multiply(p);
      search(k + 1, e, t, ordered, swap * (e / 2 + 1), e % 3 == 0 ? cycle : 0);
    }
  }

  @Override
  public Z next() {
    if (++mN == mLeast.length) {
      mLeast = new Z[2 * mN];
      search(1, Integer.MAX_VALUE, Z.ONE, 1, 1, 1);
    }
    return mLeast[mN] == null ? Z.ZERO : mLeast[mN];
  }
}
