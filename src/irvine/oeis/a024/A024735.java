package irvine.oeis.a024;

import irvine.oeis.recur.SelfConvolutionSequence;

/**
 * A024735 a(n) = Sum_{i=1..floor((n+1)/4)} a(2*i-1) * a(n-2*i+1), with a(1)=2 and a(2)=a(3)=1.
 * @author Sean A. Irvine
 */
public class A024735 extends SelfConvolutionSequence {

  /** Construct the sequence. */
  public A024735() {
    super(n -> (n + 1) / 4, 2, 1, 1);
  }
}
