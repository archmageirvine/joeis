package irvine.oeis.a067;

import irvine.oeis.HyperoperationSequence;

/**
 * A067652 a(n) = H_n(2,3) = H_(n-1)(2,4) where H_n is the n-th hyperoperator.
 * @author Georg Fischer
 */
public class A067652 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A067652() {
    super(0, n -> hyper(n, 2, 3));
  }
}
