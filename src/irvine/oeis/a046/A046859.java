package irvine.oeis.a046;

import irvine.oeis.HyperoperationSequence;

/**
 * A046859 Simplified Ackermann function (main diagonal of Ackermann-P\u00e9ter function).
 * @author Georg Fischer
 */
public class A046859 extends HyperoperationSequence {

  /** Construct the sequence. */
  public A046859() {
    super(0, n -> hyper(n, 2, n + 3).subtract(3));
  }
}
