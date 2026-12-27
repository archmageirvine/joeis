package irvine.oeis.a229;

import irvine.oeis.triangle.DivisorRows;

/**
 * A229945 Triangle read by rows in which row n lists the union of the primes &lt;= n and the divisors of n.
 * @author Gregory Morse
 */
public class A229945 extends DivisorRows {

  /** Construct the sequence. */
  public A229945() {
    super(1, 1, DivisorRows::primesAndDivisors);
  }
}
