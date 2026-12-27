package irvine.oeis.a335;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A335572 Irregular triangle whose row n is the set of numbers d+n/d where d is a divisor of n.
 * @author Gregory Morse
 */
public class A335572 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A335572() {
    super(1, 1, n -> pairedSums(n, true));
  }
}
