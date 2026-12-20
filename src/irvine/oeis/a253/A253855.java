package irvine.oeis.a253;

import irvine.oeis.HyperoperationSequence;

/**
 * A253855 a(n) = H_n(4,2) where H_n is the n-th hyperoperator.
 * @author Georg Fischer
 */
public class A253855 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A253855() {
    super(0, n -> hyper(n, 4, 2));
  }
}
