package irvine.oeis.a002;

import irvine.oeis.ConvolutionSequence;

/**
 * A002122 a(n) = Sum_{t=0..n} g(t)*g(n-t) where g(t) = A002121(t).
 * @author Sean A. Irvine
 */
public class A002122 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A002122() {
    super(0, new A002121());
  }
}
