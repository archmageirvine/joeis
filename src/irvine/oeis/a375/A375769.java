package irvine.oeis.a375;

import irvine.oeis.DirectSequence;
import irvine.oeis.a130.A130233;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A375769 The indices of the terms of A375768 in the Fibonacci sequence.
 * @author Gregory Morse
 */
public class A375769 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A375769() {
    super(1, DirectSequence.create(new A130233()), new A375768());
  }
}
