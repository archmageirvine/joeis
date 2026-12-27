package irvine.oeis.a181;

import irvine.oeis.base.StrongCoprimeStatistics;

/**
 * A181832 The product of the positive integers &lt;= n that are strongly prime to n.
 * @author Gregory Morse
 */
public class A181832 extends StrongCoprimeStatistics {

  /** Construct the sequence. */
  public A181832() {
    super(Mode.PRODUCT, false, 1);
  }
}
