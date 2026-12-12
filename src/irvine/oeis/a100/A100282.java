package irvine.oeis.a100;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A100282 a(n) = A100280(A100280(n)).
 * @author Gregory Morse
 */
public class A100282 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A100282() {
    super(0, DirectSequence.create(new A100280()), new A100280());
  }
}
