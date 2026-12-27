package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181834 The number of primes &lt;= n that are strongly prime to n.
 * @author Gregory Morse
 */
public class A181834 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181834() {
    super(Mode.COUNT, true, 1);
  }
}
