package irvine.oeis.a402;

import irvine.oeis.InverseSequence;

/**
 * A402947 Smallest m such that A402788(m) = n.
 * @author Sean A. Irvine
 */
public class A402947 extends InverseSequence {

  /** Construct the sequence. */
  public A402947() {
    super(0, 0, new A402788());
  }
}
