package irvine.oeis.a322;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A322075 Number of factorizations of n into nonprime squarefree numbers &gt; 1.
 * @author Gregory Morse
 */
public class A322075 extends RestrictedFactorizationSequence {

  /** Construct the sequence. */
  public A322075() {
    super(n -> Functions.OMEGA.i(n) > 1 && Predicates.SQUARE_FREE.is(n), false);
  }
}
