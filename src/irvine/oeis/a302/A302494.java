package irvine.oeis.a302;

import java.util.Arrays;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;

/**
 * A302494 Products of distinct primes of squarefree index.
 * @author Gregory Morse
 */
public class A302494 extends FilterSequence {

  /** Construct the sequence. */
  public A302494() {
    super(1, new A005117(), k -> Arrays.stream(Jaguar.factor(k).toZArray()).allMatch(p -> Predicates.SQUARE_FREE.is(Functions.PRIME_PI.z(p))));
  }
}
