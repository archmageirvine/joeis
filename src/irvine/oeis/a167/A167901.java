package irvine.oeis.a167;

import irvine.oeis.DirectSequence;
import irvine.oeis.a075.A075380;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A167901 A075380(A075380(n)).
 * @author Gregory Morse
 */
public class A167901 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A167901() {
    super(1, DirectSequence.create(new A075380()), new A075380());
  }
}
