package irvine.oeis.a276;

import irvine.oeis.DirectSequence;
import irvine.oeis.a048.A048675;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A276073 A276076-polynomials evaluated at x=2: a(n) = A048675(A276076(n)).
 * @author Gregory Morse
 */
public class A276073 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A276073() {
    super(0, DirectSequence.create(new A048675()), new A276076());
  }
}
