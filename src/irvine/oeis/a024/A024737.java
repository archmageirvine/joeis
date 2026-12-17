package irvine.oeis.a024;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A024737 a(n) = Sum_{i=1..floor((n+1)/4)} a(2*i-1) * a(n-2*i+1), with a(1)=3 and a(2)=a(3)=1.
 * @author Sean A. Irvine
 */
public class A024737 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A024737() {
    super(n -> (n + 1) / 4, 3, 1, 1);
  }
}
