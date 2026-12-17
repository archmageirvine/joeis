package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025250 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 0, 1, 1, 0.
 * @author Sean A. Irvine
 */
public class A025250 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025250() {
    super(3, 0, 1, 1);
  }
}
