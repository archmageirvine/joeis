package irvine.oeis.a269;

import irvine.math.z.Z;
import irvine.oeis.LudicSieve;
import irvine.oeis.Sequence1;

/**
 * A269384 Permutation of natural numbers: a(1) = 1, a(n) = A255127(A001511(n), a(A003602(n))) - 1.
 * @author Gregory Morse
 */
public class A269384 extends Sequence1 {

  private final LudicSieve mSieve = new LudicSieve();
  private long mN = 0;

  private Z term(final long n) {
    if (n == 1) {
      return Z.ONE;
    }
    final int zeros = Long.numberOfTrailingZeros(n);
    return mSieve.a(zeros + 1, term(((n >>> zeros) >>> 1) + 1)).subtract(1);
  }

  @Override
  public Z next() {
    return term(++mN);
  }
}
