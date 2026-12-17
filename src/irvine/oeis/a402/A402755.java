package irvine.oeis.a402;

import irvine.oeis.a403.A403130;
import irvine.oeis.cons.ContinuedFractionSequence;

/**
 * A402755 Continued fraction expansion of Sum_{k&gt;=0} 1/2^Fibonacci(2*k) (A403130).
 * @author Sean A. Irvine
 */
public class A402755 extends ContinuedFractionSequence {

  /** Construct the sequence. */
  public A402755() {
    super(0, new A403130());
  }
}
