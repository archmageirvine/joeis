package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025264 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-1)*a(1) for n &gt;= 4, starting 2,1,1.
 * @author Sean A. Irvine
 */
public class A025264 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025264() {
    super(1, 2, 1, 1);
  }
}
