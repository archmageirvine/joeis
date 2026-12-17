package irvine.oeis.a020;

import irvine.oeis.InverseSequence;

/**
 * A020954 Least k such that A020952(k) = n.
 * @author Sean A. Irvine
 */
public class A020954 extends InverseSequence {

  /** Construct the sequence. */
  public A020954() {
    super(new A020952());
  }
}
