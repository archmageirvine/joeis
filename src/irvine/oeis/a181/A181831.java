package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181831 The sum of positive integers &lt;= n that are strongly prime to n.
 * @author Gregory Morse
 */
public class A181831 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181831() {
    super(Mode.SUM, false, 1);
  }
}
