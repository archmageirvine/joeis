package irvine.oeis.a383;

import irvine.oeis.DirectSequence;
import irvine.oeis.a378.A378762;
import irvine.oeis.a382.A382499;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A383590 a(n) = A378762(A382499(n)).
 * @author Gregory Morse
 */
public class A383590 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A383590() {
    super(1, DirectSequence.create(new A378762()), new A382499());
  }
}
