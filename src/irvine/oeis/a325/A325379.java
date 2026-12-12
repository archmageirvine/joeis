package irvine.oeis.a325;

import irvine.oeis.DirectSequence;
import irvine.oeis.a033.A033879;
import irvine.oeis.a228.A228058;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A325379 a(n) = A033879(A228058(n)).
 * @author Gregory Morse
 */
public class A325379 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A325379() {
    super(1, DirectSequence.create(new A033879()), new A228058());
  }
}
