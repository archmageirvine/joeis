package irvine.oeis.a261;

import irvine.oeis.DirectSequence;
import irvine.oeis.a065.A065650;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A261294 a(n) = A065650(A065650(n)).
 * @author Gregory Morse
 */
public class A261294 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A261294() {
    super(0, DirectSequence.create(new A065650()), new A065650());
  }
}
