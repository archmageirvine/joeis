package irvine.oeis.a121;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A121715 A121713(A121713(n)).
 * @author Gregory Morse
 */
public class A121715 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A121715() {
    super(1, DirectSequence.create(1, new A121713()), new A121713());
  }
}
