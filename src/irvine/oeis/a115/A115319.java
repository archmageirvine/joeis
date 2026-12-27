package irvine.oeis.a115;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A115319 a(n) = A115318(A115318(n)).
 * @author Gregory Morse
 */
public class A115319 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A115319() {
    super(1, DirectSequence.create(new A115318()), new A115318());
  }
}
