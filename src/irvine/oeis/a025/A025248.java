package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025248 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 1, 0, 2, 2.
 * @author Sean A. Irvine
 */
public class A025248 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025248() {
    super(3, 1, 0, 2);
  }
}
