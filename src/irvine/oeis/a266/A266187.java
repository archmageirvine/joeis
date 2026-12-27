package irvine.oeis.a266;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000225;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A266187 a(n) = A266196(A000225(n)); index of (2^n)-1 in A266195.
 * @author Gregory Morse
 */
public class A266187 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A266187() {
    super(1, new A000225().skip(1), DirectSequence.create(new A266196())::a);
  }
}
