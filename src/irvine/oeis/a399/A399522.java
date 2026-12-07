package irvine.oeis.a399;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a001.A001694;

/**
 * A399522 Indices of the Achilles numbers (A052486) in the sequence of powerful numbers (A001694).
 * @author Gregory Morse
 */
public class A399522 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A399522() {
    super(1, 1, new A001694(), n -> !n.isOne() && Predicates.ACHILLES.is(n));
  }
}
