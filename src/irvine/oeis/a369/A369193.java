package irvine.oeis.a369;

import irvine.oeis.transform.BinomialTransformSequence;

/**
 * A369193 Number of labeled simple graphs with n vertices and at most as many edges as covered (non-isolated) vertices.
 * @author Gregory Morse
 */
public class A369193 extends BinomialTransformSequence {

  /** Construct the sequence. */
  public A369193() {
    super(0, new A369191(), 0);
  }
}
