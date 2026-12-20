package irvine.oeis.a002;

import irvine.oeis.ConvolutionSequence;

/**
 * A002125 a(n) = Sum_{k=0..n} f(k)*f(n-k) where f(k) = A002124(k).
 * @author Sean A. Irvine
 */
public class A002125 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A002125() {
    super(0, new A002124());
  }
}
