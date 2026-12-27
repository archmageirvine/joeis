package irvine.oeis.a177;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A177275 Primes which are a concatenation of some permutation of the first 5 primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A177275 extends FiniteSequence {

  /** Construct the sequence. */
  public A177275() {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    final TreeSet<Long> solutions = new TreeSet<>();
    final Permutation perm = new Permutation(new int[] {2, 3, 5, 7, 11});
    int[] p;
    while ((p = perm.next()) != null) {
      long n = 0;
      for (final int t : p) {
        n = n * (t > 9 ? 100 : 10) + t;
      }
      if (primes.isPrime(n)) {
        solutions.add(n);
      }
    }
    for (final long n : solutions) {
      add(Z.valueOf(n));
    }
  }
}
