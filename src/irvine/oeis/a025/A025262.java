package irvine.oeis.a025;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A025262 a(n) = a(1)*a(n-1) + a(2)*a(n-2) + ... + a(n-1)*a(1) for n &gt;= 4.
 * @author Sean A. Irvine
 */
public class A025262 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A025262() {
    super(1, 1, 1, 1);
  }
}
