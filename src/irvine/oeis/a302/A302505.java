package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302505 Numbers whose prime indices are squarefree and have disjoint prime indices.
 * @author Gregory Morse
 */
public class A302505 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302505() {
    super(true, p -> Functions.MOBIUS.i(product(p)) != 0);
  }
}
