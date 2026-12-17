package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025276 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-1)*a(1) for n &gt;= 5, with a(1) = 1, a(2) = a(3) = 0, a(4) = 1.
 * @author Sean A. Irvine
 */
public class A025276 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025276() {
    super(1, 1, 0, 0, 1);
  }
}
