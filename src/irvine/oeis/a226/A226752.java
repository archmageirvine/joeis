package irvine.oeis.a226;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A226752 Possible total sums of three 3-digit primes that together use all nonzero digits 1-9.
 * @author Georg Fischer, Gregory Morse
 */
public class A226752 extends FiniteSequence {

  /** Construct the sequence. */
  public A226752() {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final TreeSet<Z> sums = new TreeSet<>();
    final Permutation perm = new Permutation(new int[] {1, 2, 3, 4, 5, 6, 7, 8, 9});
    int[] p;
    while ((p = perm.next()) != null) {
      if (p[0] < p[3] && p[3] < p[6]) {
        final int a = 100 * p[0] + 10 * p[1] + p[2];
        final int b = 100 * p[3] + 10 * p[4] + p[5];
        final int c = 100 * p[6] + 10 * p[7] + p[8];
        if (prime.isPrime(a) && prime.isPrime(b) && prime.isPrime(c)) {
          sums.add(Z.valueOf(a + b + c));
        }
      }
    }
    for (final Z n : sums) {
      add(n);
    }
  }
}
