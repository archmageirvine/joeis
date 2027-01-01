package irvine.oeis.a238;

import java.util.ArrayList;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A238580 a(n) = |{0 &lt; k &lt;= n: 2*k + 1 and prime(k)*prime(n) - 2 are both prime}|.
 * @author Gregory Morse
 */
public class A238580 extends Sequence1 {

  private final List<Long> mPrimes = new ArrayList<>();
  private long mN = 0;

  @Override
  public Z next() {
    final long p = Functions.PRIME.l(++mN);
    if (Predicates.PRIME.is(2 * mN + 1)) {
      mPrimes.add(p);
    }
    long count = 0;
    for (final long q : mPrimes) {
      if (Predicates.PRIME.is(Math.multiplyExact(p, q) - 2)) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }
}
