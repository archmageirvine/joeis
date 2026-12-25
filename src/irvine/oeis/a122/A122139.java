package irvine.oeis.a122;

import irvine.oeis.DirectSequence;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A122139 Primes from A122136 corresponding to the indices A122138.
 * @author Gregory Morse
 */
public class A122139 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A122139() {
    super(1, DirectSequence.create(new A122136()), new A122138());
  }
}
