package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A144552 Triangular numbers n*(n+1)/2 such that the three numbers n, n+1 and A001222(n) + A001222(n+1) are all composite.
 * @author Gregory Morse
 */
public class A144552 extends FilterSequence {

  /** Construct the sequence. */
  public A144552() {
    super(1, new A000217(), (k, n) -> Predicates.COMPOSITE.is(k) && Predicates.COMPOSITE.is(k + 1L)
      && Predicates.COMPOSITE.is(Functions.BIG_OMEGA.i(k) + Functions.BIG_OMEGA.i(k + 1L)));
  }
}
