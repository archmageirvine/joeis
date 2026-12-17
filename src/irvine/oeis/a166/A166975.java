package irvine.oeis.a166;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A166975 Four-digit primes such that, if the digits are ABCD, then AB+CD and A+B+C+D are also primes.
 * @author Georg Fischer
 */
public class A166975 extends FiniteSequence {

  /** Construct the sequence. */
  public A166975() {
    super(1, FINITE, IntStream.range(1000, 10000).filter(n -> Predicates.PRIME.is(n) && Predicates.PRIME.is(n / 100 + n % 100) && Predicates.PRIME.is(Functions.DIGIT_SUM.i(n))).toArray());
  }
}
