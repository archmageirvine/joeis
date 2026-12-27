package irvine.oeis.a279;

import irvine.oeis.a000.A000120;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A279345 a(n) = A000120(A279341(n)).
 * @author Gregory Morse
 */
public class A279345 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A279345() {
    super(1, new A000120(), new A279341());
  }
}
