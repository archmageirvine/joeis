package irvine.oeis.a024;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A024743 a(n) = Sum_{i=1..floor((n+1)/4)} a(2*i-1) * a(n-2*i+1), with a(1)=3, a(2)=1, and a(3)=2.
 * @author Sean A. Irvine
 */
public class A024743 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A024743() {
    super(n -> (n + 1) / 4, 3, 1, 2);
  }
}
