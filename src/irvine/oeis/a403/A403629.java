package irvine.oeis.a403;

import irvine.factor.util.PowerfulNumberUtils;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001597;

/**
 * A403629 Perfect powers that are exponentially squarefree numbers.
 * @author Gregory Morse
 */
public class A403629 extends FilterSequence {

  /** Construct the sequence. */
  public A403629() {
    super(1, new A001597(), n -> PowerfulNumberUtils.allExponents(n, e -> Predicates.SQUARE_FREE.is(e)));
  }
}
