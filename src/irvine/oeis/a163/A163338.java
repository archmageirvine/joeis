package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163338 Peano curve in an N x N grid, one-based, starting rightwards from the top-left corner.
 * @author Gregory Morse
 */
public class A163338 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163338() {
    super(1, new A163334(), v -> v.add(1));
  }
}
