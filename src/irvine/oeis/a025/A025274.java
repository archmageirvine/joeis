package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025274 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-1)*a(1) for n &gt;= 5, starting 1,1,1,0.
 * @author Sean A. Irvine
 */
public class A025274 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025274() {
    super(1, 1, 1, 1, 0);
  }
}
