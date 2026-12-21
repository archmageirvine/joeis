package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302534 Squarefree numbers whose prime indices are also squarefree and have disjoint prime indices.
 * @author Gregory Morse
 */
public class A302534 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302534() {
    super(true, p -> distinct(p) && Functions.MOBIUS.i(product(p)) != 0);
  }
}
