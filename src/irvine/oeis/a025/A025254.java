package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025254 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 3, 1, 1, 3.
 * @author Sean A. Irvine
 */
public class A025254 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025254() {
    super(3, 3, 1, 1);
  }
}
