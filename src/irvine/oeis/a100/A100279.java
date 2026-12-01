package irvine.oeis.a100;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000032;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A100279 a(n) = A100107(A000032(n)).
 * @author Gregory Morse
 */
public class A100279 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A100279() {
    super(0, DirectSequence.create(new A100107()), new A000032());
  }
}
