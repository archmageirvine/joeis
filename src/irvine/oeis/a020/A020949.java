package irvine.oeis.a020;

import irvine.oeis.InverseSequence;

/**
 * A020949 Least k such that A(k) = n, where A( ) is sequence A020945.
 * @author Sean A. Irvine
 */
public class A020949 extends InverseSequence {

  /** Construct the sequence. */
  public A020949() {
    super(new A020945());
  }
}
