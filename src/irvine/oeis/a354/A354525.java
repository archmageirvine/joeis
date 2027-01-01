package irvine.oeis.a354;

import irvine.oeis.FilterPositionSequence;

/**
 * A354525 Numbers k such that A354512(k) = A001221(k).
 * @author Gregory Morse
 */
public class A354525 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354525() {
    super(1, 1, new A354527(), n -> n.isZero());
  }
}
