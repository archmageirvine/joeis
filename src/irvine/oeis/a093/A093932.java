package irvine.oeis.a093;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A093932 For n &gt; 0, a(n+1) is the least prime not already used such that abs(a(n+1)-a(n))/2n is prime.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A093932 extends FiniteSequence {

  /** Construct the sequence. */
  public A093932() {
    super(1, FINITE, 3);
    final Fast prime = new Fast();
    final Set<Long> seen = new HashSet<>();
    long t = 3;
    // Once t divides 2n every candidate is a multiple of t.
    for (long step = 2; step % t != 0; step += 2) {
      seen.add(t);
      for (long p = 2; ; p = prime.nextPrime(p)) {
        final long d = Math.abs(p - t);
        if (d % step == 0 && !seen.contains(p) && prime.isPrime(d / step)) {
          t = p;
          add(Z.valueOf(t));
          break;
        }
      }
    }
  }
}
