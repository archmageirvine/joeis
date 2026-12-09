package irvine.oeis.a382;

import irvine.oeis.DirectSequence;
import irvine.oeis.a001.A001622;
import irvine.oeis.a003.A003602;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A382130 Fractalization of the golden ratio.
 * @author Gregory Morse
 */
public class A382130 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A382130() {
    super(1, DirectSequence.create(new A001622()), new A003602());
  }
}
