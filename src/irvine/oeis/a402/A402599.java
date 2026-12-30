package irvine.oeis.a402;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A402599 Nonsquarefree numbers that have no p^p-factors and whose least prime factor appears with multiplicity 1.
 * @author Gregory Morse
 */
public class A402599 extends FilterSequence {

  /** Construct the sequence. */
  public A402599() {
    super(1, new A402597(), k -> !Predicates.SQUARE_FREE.is(k));
  }
}
