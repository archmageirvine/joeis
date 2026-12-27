package irvine.oeis.a279;

import irvine.oeis.a000.A000120;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A279346 a(n) = A000120(A279343(n)).
 * @author Gregory Morse
 */
public class A279346 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A279346() {
    super(1, new A000120(), new A279343());
  }
}
