package irvine.oeis.a245;

import irvine.oeis.a091.A091205;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A245821 Permutation of natural numbers: a(n) = A091205(A245703(n)).
 * @author Gregory Morse
 */
public class A245821 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A245821() {
    super(1, new A091205(), new A245703());
  }
}
