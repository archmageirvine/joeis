package irvine.oeis.a020;

import irvine.oeis.InverseSequence;

/**
 * A020947 Least k such that A(k) = n, where A( ) is sequence A020943.
 * @author Sean A. Irvine
 */
public class A020947 extends InverseSequence {

  /** Construct the sequence. */
  public A020947() {
    super(new A020943());
  }
}
