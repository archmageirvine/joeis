package irvine.oeis.a353;

import irvine.oeis.DirectSequence;
import irvine.oeis.a019.A019565;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A353955 a(n) = A019565(A353709(n)).
 * @author Gregory Morse
 */
public class A353955 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A353955() {
    super(0, DirectSequence.create(new A019565()), new A353709());
  }
}
