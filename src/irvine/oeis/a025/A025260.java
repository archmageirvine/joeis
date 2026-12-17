package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025260 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-3)*a(3) for n &gt;= 4, with initial terms 2, -2, 1, 2.
 * @author Sean A. Irvine
 */
public class A025260 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025260() {
    super(3, 2, -2, 1);
  }
}
