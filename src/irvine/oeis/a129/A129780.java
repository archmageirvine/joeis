package irvine.oeis.a129;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a001.A001359;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A129780 The prime(n)-th lower twin prime.
 * @author Gregory Morse
 */
public class A129780 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A129780() {
    super(1, DirectSequence.create(new A001359()), new A000040());
  }
}
