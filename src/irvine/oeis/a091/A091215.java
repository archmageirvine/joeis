package irvine.oeis.a091;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a014.A014580;

/**
 * A091215 A014580-indices of irreducible GF(2)[X]-polynomials that are composite integers.
 * @author Gregory Morse
 */
public class A091215 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A091215() {
    super(1, 1, new A014580(), n -> !Predicates.PRIME.is(n));
  }
}
