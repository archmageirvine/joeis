package irvine.oeis.a153;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A153048 Numbers n with property that n^2 is a concatenation of two 3-digit primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A153048 extends FiniteSequence {

  private static boolean isConcatenation(final int square) {
    return square % 1000 >= 100 && Predicates.PRIME.is(square / 1000) && Predicates.PRIME.is(square % 1000);
  }

  protected A153048(final boolean prime, final boolean square) {
    super(1, FINITE, IntStream.range(317, 1000)
      .filter(k -> (!prime || Predicates.PRIME.is(k)) && isConcatenation(k * k))
      .map(k -> square ? k * k : k).toArray());
  }

  /** Construct the sequence. */
  public A153048() {
    this(false, false);
  }
}
