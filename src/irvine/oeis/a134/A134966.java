package irvine.oeis.a134;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A134966 Primes that use all of the prime digits 2,3,5,7 exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A134966 extends FiniteSequence {

  protected A134966(final int prefix, final boolean emirp, final int... digits) {
    super(1, FINITE, new Z[0]);
    final Fast primes = new Fast();
    final Permutation perm = new Permutation(digits);
    int[] p;
    while ((p = perm.next()) != null) {
      if (prefix != 0 || p[0] != 0) {
        long n = prefix;
        for (final int d : p) {
          n = 10 * n + d;
        }
        if (primes.isPrime(n) && (!emirp || primes.isPrime(Functions.REVERSE.l(n)))) {
          add(Z.valueOf(n));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A134966() {
    this(0, false, 2, 3, 5, 7);
  }
}
