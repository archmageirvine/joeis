package irvine.oeis.a189;

import irvine.oeis.HyperoperationSequence;

/**
 * A189896 Weak Ackermann numbers: H_n(n,n) where H_n is the n-th hyperoperator.
 * @author Georg Fischer
 */
public class A189896 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A189896() {
    super(0, n -> hyper(n, n, n));
  }
}
