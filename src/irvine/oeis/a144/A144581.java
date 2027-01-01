package irvine.oeis.a144;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A144581 Triangular numbers k*(k+1)/2 such that (number of prime factors of k) + (number of prime factors of k+1) is composite.
 * @author Gregory Morse
 */
public class A144581 extends FilterSequence {

  /** Construct the sequence. */
  public A144581() {
    super(1, new A000217(), (k, n) -> k > 0 && Predicates.COMPOSITE.is(Functions.BIG_OMEGA.i(k) + Functions.BIG_OMEGA.i(k + 1L)));
  }
}
