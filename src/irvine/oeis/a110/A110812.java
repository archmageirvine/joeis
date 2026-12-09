package irvine.oeis.a110;

import irvine.oeis.DirectSequence;
import irvine.oeis.a002.A002193;
import irvine.oeis.a003.A003602;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A110812 Fractalization of sqrt(2).
 * @author Gregory Morse
 */
public class A110812 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A110812() {
    super(1, DirectSequence.create(new A002193()), new A003602());
  }
}
