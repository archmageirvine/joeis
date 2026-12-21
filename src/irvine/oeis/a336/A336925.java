package irvine.oeis.a336;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A336925 Lexicographically earliest infinite sequence such that a(i) = a(j) =&gt; A336147(1+sigma(i)) = A336147(1+sigma(j)), for all i, j &gt;= 1.
 * @author Gregory Morse
 */
public class A336925 extends Sequence1 {

  private final Map<List<Long>, Z> mLabels = new HashMap<>();
  private long mN = 0;

  @Override
  public Z next() {
    // The exponents in the conjugate factorization (A122111) are
    // successive gaps between the indices of the distinct primes.
    final Z m = Functions.SIGMA1.z(++mN).add(1);
    final Z[] primes = Jaguar.factor(m).toZArray();
    final List<Long> key = new ArrayList<>();
    long prev = 0;
    for (final Z p : primes) {
      final long index = Functions.PRIME_PI.l(p);
      key.add(index - prev);
      prev = index;
    }
    Collections.sort(key);
    key.add(primes[0].longValueExact());
    return mLabels.computeIfAbsent(key, k -> Z.valueOf(mLabels.size() + 1));
  }
}
