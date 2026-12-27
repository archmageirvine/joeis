package irvine.oeis.a325;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A325136 The product of primes &lt;= 2n that are strongly prime to 2n, bisection of A181836.
 * @author Gregory Morse
 */
public class A325136 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A325136() {
    super(Mode.PRODUCT, true, 2);
  }
}
