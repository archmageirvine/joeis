package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025279 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ...+ a(n-1)*a(1) for n &gt;= 5, starting 1,0,-1,1.
 * @author Sean A. Irvine
 */
public class A025279 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025279() {
    super(1, 1, 0, -1, 1);
  }
}
