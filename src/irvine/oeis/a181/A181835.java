package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181835 The sum of the primes &lt;= n that are strongly prime to n.
 * @author Gregory Morse
 */
public class A181835 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181835() {
    super(Mode.SUM, true, 1);
  }
}
