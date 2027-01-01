package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A144523 Triangular numbers n*(n+1)/2 with n and n+1 composite, where number of prime factors in n &gt; number of prime factors in n+1.
 * @author Gregory Morse
 */
public class A144523 extends FilterSequence {

  /** Construct the sequence. */
  public A144523() {
    super(1, new A000217(), (k, n) -> Predicates.COMPOSITE.is(k) && Predicates.COMPOSITE.is(k + 1L)
      && Functions.BIG_OMEGA.i(k) > Functions.BIG_OMEGA.i(k + 1L));
  }
}
