package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302597 Squarefree numbers whose prime indices are powers of a common prime number.
 * @author Gregory Morse
 */
public class A302597 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302597() {
    super(true, p -> distinct(p) && Functions.OMEGA.i(product(p)) <= 1);
  }
}
