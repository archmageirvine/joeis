package irvine.oeis.a343;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A343067 Perimeter of integer-sided primitive triangles (a, b, c) whose angle B = 2*C.
 * @author Gregory Morse
 */
public class A343067 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A343067() {
    super(Order.COMMON_SIDE, Measure.PERIMETER);
  }
}
