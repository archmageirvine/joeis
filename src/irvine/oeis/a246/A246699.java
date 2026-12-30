package irvine.oeis.a246;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a245.A245569;

/**
 * A246699 Squarefree n such that C(2^n - 1, n) is also squarefree, where C is the binomial coefficient.
 * @author Gregory Morse
 */
public class A246699 extends FilterSequence {

  /** Construct the sequence. */
  public A246699() {
    super(1, new A245569().skip(), Predicates.SQUARE_FREE::is);
  }
}
