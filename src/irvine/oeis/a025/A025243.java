package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025243 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 1, 2, 1, 1.
 * @author Sean A. Irvine
 */
public class A025243 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025243() {
    super(3, 1, 2, 1);
  }
}
