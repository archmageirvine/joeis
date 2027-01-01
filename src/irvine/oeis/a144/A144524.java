package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A144524 Triangular numbers n*(n+1)/2 with n composite, where number of prime factors of n, counted with multiplicity, is less than the number of prime factors in n+1.
 * @author Gregory Morse
 */
public class A144524 extends FilterSequence {

  /** Construct the sequence. */
  public A144524() {
    super(1, new A000217(), (k, n) -> Predicates.COMPOSITE.is(k) && Functions.BIG_OMEGA.i(k) < Functions.BIG_OMEGA.i(k + 1L));
  }
}
