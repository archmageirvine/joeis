package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000961;

/**
 * A302497 Powers of primes of squarefree index.
 * @author Gregory Morse
 */
public class A302497 extends FilterSequence {

  /** Construct the sequence. */
  public A302497() {
    super(1, new A000961(), k -> k.isOne() || Predicates.SQUARE_FREE.is(Functions.PRIME_PI.z(Functions.LPF.z(k))));
  }
}
