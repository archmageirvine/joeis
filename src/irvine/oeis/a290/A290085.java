package irvine.oeis.a290;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a289.A289626;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A290085 a(n) = A289626(A000005(n)).
 * @author Gregory Morse
 */
public class A290085 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A290085() {
    super(1, DirectSequence.create(1, new A289626()), new A000005());
  }
}
