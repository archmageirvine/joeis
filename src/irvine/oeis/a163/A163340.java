package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163340 Peano curve in an N x N grid, one-based, starting downwards from the top-left corner.
 * @author Gregory Morse
 */
public class A163340 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163340() {
    super(1, new A163336(), v -> v.add(1));
  }
}
