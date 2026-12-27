package irvine.oeis.a151;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.a147.A147552;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A151837 a(n) = A151836(n)/4.
 * @author Gregory Morse
 */
public class A151837 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A151837() {
    super(2, new DifferenceSequence(2, new A147552().skip()), v -> v.divide(4));
  }
}
