package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A302521 Odd numbers whose prime indices are squarefree and have disjoint prime indices. Numbers n such that the n-th multiset multisystem is a set partition.
 * @author Gregory Morse
 */
public class A302521 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A302521() {
    super(true, p -> p[p.length - 1] > 1 && Functions.MOBIUS.i(product(p)) != 0);
  }
}
