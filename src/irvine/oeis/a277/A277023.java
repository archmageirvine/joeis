package irvine.oeis.a277;

import irvine.oeis.DirectSequence;
import irvine.oeis.a260.A260732;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A277023 a(n) = A276573(A260732(n)); For n &gt;= 1, a(n) = the next larger term right after each (n^2)-1 in the infinite trunk of least squares beanstalk.
 * @author Gregory Morse
 */
public class A277023 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A277023() {
    super(0, DirectSequence.create(0, new A276573()), new A260732());
  }
}
