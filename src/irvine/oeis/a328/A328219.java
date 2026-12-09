package irvine.oeis.a328;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.a290.A290103;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A328219 LCM of the prime indices of n, all plus 1.
 * @author Gregory Morse
 */
public class A328219 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A328219() {
    super(1, DirectSequence.create(new A290103()), new A003961());
  }
}
