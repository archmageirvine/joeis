package irvine.oeis.a117;

import irvine.oeis.DirectSequence;
import irvine.oeis.a055.A055265;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A117923 A055265(A055265(n)).
 * @author Gregory Morse
 */
public class A117923 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A117923() {
    super(1, DirectSequence.create(new A055265()), new A055265());
  }
}
