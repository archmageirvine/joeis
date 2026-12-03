package irvine.oeis.a278;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000695;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278238 a(n) = A278233(A000695(n)) = A278233(n)^2.
 * @author Gregory Morse
 */
public class A278238 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278238() {
    super(1, DirectSequence.create(new A278233()), new A000695());
  }
}
