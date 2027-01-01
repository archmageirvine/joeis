package irvine.oeis.a094;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A094514 A094512(A094512(n)).
 * @author Gregory Morse
 */
public class A094514 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A094514() {
    super(1, DirectSequence.create(new A094512()), new A094512());
  }
}
