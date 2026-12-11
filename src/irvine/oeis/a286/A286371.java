package irvine.oeis.a286;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003961;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A286371 a(n) = A286369(A003961(n)).
 * @author Gregory Morse
 */
public class A286371 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A286371() {
    super(1, DirectSequence.create(new A286369()), new A003961());
  }
}
