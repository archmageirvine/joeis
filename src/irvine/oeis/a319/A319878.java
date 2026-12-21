package irvine.oeis.a319;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A319878 Odd numbers whose product of prime indices (A003963) is a square of a squarefree number (A062503).
 * @author Gregory Morse
 */
public class A319878 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A319878() {
    super(true, p -> p[p.length - 1] > 1 && A319877.squareOfSquareFree(product(p)));
  }
}
