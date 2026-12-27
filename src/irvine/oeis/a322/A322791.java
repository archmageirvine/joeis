package irvine.oeis.a322;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A322791 Irregular triangle read by rows in which the n-th row lists the exponential divisors (or e-divisors) of n.
 * @author Gregory Morse
 */
public class A322791 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A322791() {
    super(1, 1, n -> exponentialDivisors(n));
  }
}
