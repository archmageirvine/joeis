package irvine.oeis.a076;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A076702 Distinct-digit prime powers of prime numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A076702 extends FiniteSequence {

  private static long[] powers() {
    final TreeSet<Long> values = new TreeSet<>();
    // A number with distinct digits has at most ten digits.
    for (long b = 2; b < 100000; ++b) {
      if (Predicates.PRIME.is(b)) {
        long v = b * b;
        for (int e = 2; v < 10000000000L; ++e, v *= b) {
          if (Predicates.PRIME.is(e) && Functions.DISTINCT_DIGIT_COUNT.i(v) == Functions.DIGIT_LENGTH.i(v)) {
            values.add(v);
          }
        }
      }
    }
    return values.stream().mapToLong(Long::longValue).toArray();
  }

  /** Construct the sequence. */
  public A076702() {
    super(1, FINITE, powers());
  }
}
