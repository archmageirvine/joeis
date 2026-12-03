package irvine.oeis.a129;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000040;
import irvine.oeis.a006.A006512;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A129781 The prime(n)-th upper twin prime.
 * @author Gregory Morse
 */
public class A129781 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A129781() {
    super(1, DirectSequence.create(new A006512()), new A000040());
  }
}
