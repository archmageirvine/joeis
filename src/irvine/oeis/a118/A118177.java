package irvine.oeis.a118;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A118177 a(n) = number of positive divisors of A118176(n).
 * @author Gregory Morse
 */
public class A118177 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A118177() {
    super(1, DirectSequence.create(new A000005()), new A118176());
  }
}
