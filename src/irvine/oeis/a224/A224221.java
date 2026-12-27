package irvine.oeis.a224;

import java.util.HashSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A224221 a(0)=3; for n&gt;0, a(n) is the smallest odd prime q not already in the sequence such that the n-th prime p(n) divides a(n-1)+q. If no such prime q exists, the sequence terminates.
 * @author Georg Fischer, Gregory Morse
 */
public class A224221 extends FiniteSequence {

  A224221(final boolean odd) {
    super(0, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final HashSet<Long> used = new HashSet<>();
    long q = 3;
    for (long p = 2; ; p = prime.nextPrime(p)) {
      add(Z.valueOf(q));
      used.add(q);
      if (q == p) {
        // The only possible next prime would be p itself.
        return;
      }
      final long prev = q;
      q = odd ? 3 : 2;
      while ((prev + q) % p != 0 || used.contains(q)) {
        q = prime.nextPrime(q);
      }
    }
  }

  /** Construct the sequence. */
  public A224221() {
    this(true);
  }
}
