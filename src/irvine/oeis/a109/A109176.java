package irvine.oeis.a109;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A109176 Five-digit primes which use each of the decimal digits 0 through 4 exactly once.
 * @author Georg Fischer
 */
public class A109176 extends FiniteSequence {

  /** Construct the sequence. */
  public A109176() {
    super(1, FINITE, IntStream.range(10000, 50000).filter(n -> Functions.DIGIT_SORT_DESCENDING.i(n) == 43210 && Predicates.PRIME.is(n)).toArray());
  }
}
