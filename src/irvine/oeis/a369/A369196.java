package irvine.oeis.a369;

import irvine.oeis.transform.BinomialTransformSequence;

/**
 * A369196 Number of labeled loop-graphs with n vertices and at most as many edges as covered vertices.
 * @author Gregory Morse
 */
public class A369196 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A369196() {
    super(0, new A369194(), 0);
  }
}
