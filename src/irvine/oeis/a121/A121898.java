package irvine.oeis.a121;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A121898 Triangular numbers that are sandwiched between two semiprimes; or triangular numbers t such that t-1 and t+1 are both semiprime.
 * @author Gregory Morse
 */
public class A121898 extends FilterSequence {

  /** Construct the sequence. */
  public A121898() {
    super(1, new A000217(), n -> Predicates.SEMIPRIME.is(n.subtract(1)) && Predicates.SEMIPRIME.is(n.add(1)));
  }
}
