package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181833 The number of positive integers &lt;= n that are not strongly prime to n.
 * @author Gregory Morse
 */
public class A181833 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181833() {
    super(Mode.COMPLEMENT, false, 1);
  }
}
