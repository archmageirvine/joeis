package irvine.oeis.a109;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A109288 Semiprimes equal to p*q + 1, where p and q are distinct primes.
 * @author Gregory Morse
 */
public class A109288 extends FilterSequence {

  /** Construct the sequence. */
  public A109288() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(n.subtract(1)) && !n.subtract(1).isSquare());
  }
}
