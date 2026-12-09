package irvine.oeis.a110;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001113;
import irvine.oeis.a003.A003602;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A110779 Fractalization of e.
 * @author Gregory Morse
 */
public class A110779 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A110779() {
    super(1, DirectSequence.create(new A001113()), new A003602());
  }
}
