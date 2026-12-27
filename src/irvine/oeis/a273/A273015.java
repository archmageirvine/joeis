package irvine.oeis.a273;

import java.util.TreeSet;

import irvine.factor.prime.Fast;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a025.A025487;

/**
 * A273015 Ramanujan's largely composite numbers having 3 as the greatest prime divisor.
 * @author Georg Fischer, Gregory Morse
 */
public class A273015 extends FiniteSequence {

  private static void search(final TreeSet<Z> values, final Fast prime, final long p, final long next, final Z product) {
    // If p^r first exceeds the next unused prime, an exponent of 2r or more
    // permits replacing p^r by that prime, reducing the number and increasing tau.
    long bound = 1;
    while (bound < next) {
      bound *= p;
    }
    final long q = prime.nextPrime(p);
    for (long power = q == next ? p : 1; power < bound * bound; power *= p) {
      final Z value = product.multiply(power);
      if (q == next) {
        values.add(value);
      } else {
        search(values, prime, q, next, value);
      }
    }
  }

  A273015(final int largest) {
    super(1, FINITE, new Z[0]);
    final Fast prime = new Fast();
    final TreeSet<Z> values = new TreeSet<>();
    search(values, prime, 2, prime.nextPrime(largest), Z.ONE);
    // Compare with the least number of each prime signature up to the candidate.
    final A025487 signatures = new A025487();
    Z t = signatures.next();
    int best = 0;
    for (final Z n : values) {
      while (t.compareTo(n) <= 0) {
        best = Math.max(best, Functions.SIGMA0.i(t));
        t = signatures.next();
      }
      if (Functions.SIGMA0.i(n) == best) {
        add(n);
      }
    }
  }

  /** Construct the sequence. */
  public A273015() {
    this(3);
  }
}
