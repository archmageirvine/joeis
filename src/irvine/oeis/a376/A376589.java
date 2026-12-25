package irvine.oeis.a376;

import irvine.oeis.FilterPositionSequence;

/**
 * A376589 Points of nonzero curvature in the sequence of non-perfect-powers (A007916).
 * @author Gregory Morse
 */
public class A376589 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376589() {
    super(1, 1, new A376562(), k -> !k.isZero());
  }
}
