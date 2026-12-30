package irvine.oeis.a161;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a006.A006995;

/**
 * A161388 (Odd) binary palindromes n such that 2*n + 1 is a prime.
 * @author Gregory Morse
 */
public class A161388 extends FilterSequence {

  /** Construct the sequence. */
  public A161388() {
    super(1, new A006995(), t -> Predicates.PRIME.is(t.multiply2().add(1)));
  }
}
