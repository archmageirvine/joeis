package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025277 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-1)*a(1) for n &gt;= 5, with initial values 0,0,1,1.
 * @author Sean A. Irvine
 */
public class A025277 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025277() {
    super(1, 0, 0, 1, 1);
  }
}
