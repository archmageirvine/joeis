package irvine.oeis.a241;

import irvine.oeis.FixedPointPositionSequence;

/**
 * A241912 Fixed points of A241916.
 * @author Gregory Morse
 */
public class A241912 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A241912() {
    super(1, new A241916(), 1);
  }
}
