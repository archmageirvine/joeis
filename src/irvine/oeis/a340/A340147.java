package irvine.oeis.a340;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.a247.A247074;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A340147 a(n) = A247074(A003961(n)).
 * @author Gregory Morse
 */
public class A340147 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A340147() {
    super(1, DirectSequence.create(new A247074()), new A003961());
  }
}
