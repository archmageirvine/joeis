package irvine.oeis.a346;

import irvine.oeis.triangle.DivisorAggregateRows;

/**
 * A346393 Irregular triangle read by rows: the n-th row gives the divisors of n ending with the final digit of n.
 * @author Gregory Morse
 */
public class A346393 extends DivisorAggregateRows {

  /** Construct the sequence. */
  public A346393() {
    super(1, 1, n -> filter(divisors(n), d -> d.mod(10) == n % 10));
  }
}
