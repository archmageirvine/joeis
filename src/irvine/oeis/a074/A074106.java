package irvine.oeis.a074;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A074106 a(1)=1; a(n) is the minimal unused odd prime such that the sum a(1)+a(2)+...+a(n) is divisible by n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A074106 extends FiniteSequence {

  /** Construct the sequence. */
  public A074106() {
    super(1, FINITE, 1);
    final Fast prime = new Fast();
    final Set<Long> seen = new HashSet<>();
    long sum = 1;
    for (long n = 2; ; ++n) {
      // If gcd(sum, n) > 1, it is the only possible prime.
      final long g = Functions.GCD.l(sum, n);
      long p = 3;
      while ((sum + p) % n != 0 || seen.contains(p)) {
        if (g > 1 && p >= g) {
          return;
        }
        p = prime.nextPrime(p);
      }
      seen.add(p);
      add(Z.valueOf(p));
      sum += p;
    }
  }
}
