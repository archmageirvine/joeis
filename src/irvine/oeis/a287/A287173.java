package irvine.oeis.a287;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a286.A286652;

/**
 * A287173 Unitary practical numbers that are nonsquarefree.
 * @author Gregory Morse
 */
public class A287173 extends FilterSequence {

  /** Construct the sequence. */
  public A287173() {
    super(1, new A286652(), k -> !Predicates.SQUARE_FREE.is(k));
  }
}
