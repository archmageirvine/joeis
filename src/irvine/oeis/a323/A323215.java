package irvine.oeis.a323;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a307.A307345;

/**
 * A323215 Numbers k such that row k of A322936 is not empty and has only primes as members.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A323215 extends FiniteSequence {

  /** Construct the sequence. */
  public A323215() {
    super(1, FINITE, new int[0]);
    // A prime p <= sqrt(k) dividing neither k nor k-1 would give
    // a composite entry p^2 in the row, so k must belong to A307345.
    final A307345 candidates = new A307345();
    Z k;
    while ((k = candidates.next()) != null) {
      if (is(k.intValueExact())) {
        add(k);
      }
    }
  }

  private static boolean is(final int k) {
    boolean nonempty = false;
    for (int j = 2; j < k; ++j) {
      if (Functions.GCD.i(k, j) == 1 && (k - 1) % j != 0) {
        if (!Predicates.PRIME.is(j)) {
          return false;
        }
        nonempty = true;
      }
    }
    return nonempty;
  }
}
