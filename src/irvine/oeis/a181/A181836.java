package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181836 The product of primes &lt;= n that are strongly prime to n.
 * @author Gregory Morse
 */
public class A181836 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181836() {
    super(Mode.PRODUCT, true, 1);
  }
}
