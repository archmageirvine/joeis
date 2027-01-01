package irvine.oeis.a144;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A144291 Triangular numbers n*(n-1)/2 with n and n -1 nonprime.
 * @author Gregory Morse
 */
public class A144291 extends FilterSequence {

  /** Construct the sequence. */
  public A144291() {
    super(1, new A000217(), (k, n) -> !Predicates.PRIME.is(k) && !Predicates.PRIME.is(k + 1L));
  }
}
