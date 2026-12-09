package irvine.oeis.a291;

import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000010;
import irvine.oeis.a051.A051444;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A291503 a(n) is the smallest k such that sigma(k) = phi(n), or 0 if no such k exists.
 * @author Gregory Morse
 */
public class A291503 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A291503() {
    super(1, DirectSequence.create(new A051444()), new A000010());
  }
}
