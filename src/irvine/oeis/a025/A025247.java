package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025247 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 2, 0, 1, 2.
 * @author Sean A. Irvine
 */
public class A025247 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025247() {
    super(3, 2, 0, 1);
  }
}
