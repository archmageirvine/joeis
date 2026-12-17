package irvine.oeis.a024;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A024731 a(n) = Sum_{i=1..floor((n+1)/4)} a(2*i-1) * a(n-2*i+1), with a(1)=a(2)=1 and a(3)=6.
 * @author Sean A. Irvine
 */
public class A024731 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A024731() {
    super(n -> (n + 1) / 4, 1, 1, 6);
  }
}
