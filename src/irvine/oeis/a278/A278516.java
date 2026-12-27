package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278516 Number of children the n-th node (counted from the root 0) has in the infinite trunk of least squares beanstalk tree: a(n) = A278216(A276573(n)).
 * @author Gregory Morse
 */
public class A278516 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278516() {
    super(0, DirectSequence.create(0, new A278216()), new A276573());
  }
}
