package irvine.oeis.a226;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226770 Let n+1 have proper divisors  1 &lt; d_1,...,d_k &lt; n+1; consider all proper divisors of n+d_1,...,n+d_k which did not appear earlier. Let them be d_{1,1}, d_{1,2},..., d_{k,1}, d_{k,2},..., d_{k,t}; then consider proper divisors of n+d_{1,1},...,n+d_{k,t} which did not appear earlier, repeat until no new divisor is introduced. a(n) is the total number of different divisors obtained.
 * @author Gregory Morse
 */
public class A226770 extends LambdaSequence {

  protected A226770(final boolean countPrimes) {
    super(1, n -> {
      final Set<Long> seen = new HashSet<>();
      final Deque<Long> queue = new ArrayDeque<>();
      queue.add(1L);
      long primes = 0;
      while (!queue.isEmpty()) {
        final long m = n + queue.remove();
        if (countPrimes && Z.valueOf(m).isProbablePrime()) {
          ++primes;
        }
        for (final Z d : Jaguar.factor(m).divisors()) {
          final long k = d.longValue();
          if (k > 1 && k < m && seen.add(k)) {
            queue.add(k);
          }
        }
      }
      return Z.valueOf(countPrimes ? primes : seen.size());
    });
  }

  /** Construct the sequence. */
  public A226770() {
    this(false);
  }
}
