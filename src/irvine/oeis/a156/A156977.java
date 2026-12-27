package irvine.oeis.a156;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A156977 Numbers n such that n^2 contains every decimal digit exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A156977 extends FiniteSequence {

  /** Construct the sequence. */
  public A156977() {
    super(1, FINITE, IntStream.range(31623, 100000).filter(n -> Predicates.DISTINCT_DIGITS.is(10, (long) n * n)).toArray());
  }
}
