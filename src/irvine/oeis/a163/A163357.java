package irvine.oeis.a163;

import irvine.oeis.a054.A054238;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A163357 Hilbert curve in N X N grid, starting rightwards from the top-left corner, listed by descending antidiagonals.
 * @author Gregory Morse
 */
public class A163357 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A163357() {
    super(0, new A163355(), new A054238());
  }
}
