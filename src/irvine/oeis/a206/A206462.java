package irvine.oeis.a206;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A206462 Primes p such that p + nextprime(p) is a squarefree number (A005117).
 * @author Gregory Morse
 */
public class A206462 extends FilterSequence {

  /** Construct the sequence. */
  public A206462() {
    super(1, new A000040(), p -> Predicates.SQUARE_FREE.is(p.add(Functions.NEXT_PRIME.z(p))));
  }
}
