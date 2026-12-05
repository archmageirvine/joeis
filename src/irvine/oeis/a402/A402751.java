package irvine.oeis.a402;

import irvine.oeis.cons.ContinuedFractionSequence;

/**
 * A402751 Continued fraction expansion of Sum_{k&gt;=0} 1/Fibonacci(2*k+1)!.
 * @author Sean A. Irvine
 */
public class A402751 extends ContinuedFractionSequence {

  /** Construct the sequence. */
  public A402751() {
    super(0, new A402752(), 1000);
  }
}

