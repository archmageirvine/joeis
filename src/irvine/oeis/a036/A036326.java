package irvine.oeis.a036;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A036326 Composite numbers n such that juxtaposition of prime factors of n has length 2.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A036326 extends FiniteSequence {

  /** Construct the sequence. */
  public A036326() {
    super(1, FINITE, IntStream.rangeClosed(4, 49).filter(n -> Predicates.SEMIPRIME.is(n) && Functions.GPF.i(n) < 10).toArray());
  }
}
