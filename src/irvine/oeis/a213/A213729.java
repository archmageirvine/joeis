package irvine.oeis.a213;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000035;
import irvine.oeis.a179.A179016;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A213729 Sequence A179016 reduced modulo 2.
 * @author Gregory Morse
 */
public class A213729 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A213729() {
    super(0, DirectSequence.create(new A000035()), new A179016());
  }
}
