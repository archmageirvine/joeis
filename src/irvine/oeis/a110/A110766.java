package irvine.oeis.a110;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000796;
import irvine.oeis.a003.A003602;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A110766 Fractalization of Pi.
 * @author Gregory Morse
 */
public class A110766 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A110766() {
    super(1, DirectSequence.create(new A000796()), new A003602());
  }
}
