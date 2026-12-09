package irvine.oeis.a087;

import irvine.oeis.InverseSequence;

/**
 * A087710 Least k &gt;= 6 such that A087666(k) = n.
 * @author Sean A. Irvine
 */
public class A087710 extends InverseSequence {

  /** Construct the sequence. */
  public A087710() {
    super(0, 0, new A087666());
  }
}
