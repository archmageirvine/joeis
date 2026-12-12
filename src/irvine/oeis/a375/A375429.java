package irvine.oeis.a375;

import irvine.oeis.DirectSequence;
import irvine.oeis.a051.A051903;
import irvine.oeis.a130.A130233;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A375429 The indices of the terms of A375428 in the Fibonacci sequence.
 * @author Gregory Morse
 */
public class A375429 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A375429() {
    super(1, DirectSequence.create(new A130233()), new A051903());
  }
}
