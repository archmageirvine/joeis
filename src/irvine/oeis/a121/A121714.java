package irvine.oeis.a121;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A121714 A121711(A121711(n)).
 * @author Gregory Morse
 */
public class A121714 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A121714() {
    super(1, DirectSequence.create(1, new A121711()), new A121711());
  }
}
