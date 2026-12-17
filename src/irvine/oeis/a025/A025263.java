package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025263 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-1)*a(1) for n &gt;= 4, with initial terms 1,2,1.
 * @author Sean A. Irvine
 */
public class A025263 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025263() {
    super(1, 1, 2, 1);
  }
}
