package irvine.oeis.a343;

import irvine.oeis.triangle.DivisorChainRows;

/**
 * A343662 Irregular triangle read by rows where T(n,k) is the number of strict length k chains of divisors of n, 0 &lt;= k &lt;= Omega(n) + 1.
 * @author Gregory Morse
 */
public class A343662 extends DivisorChainRows {

  /** Construct the sequence. */
  public A343662() {
    super(1, n -> chains(n, Chain.ANY));
  }
}
