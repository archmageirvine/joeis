package irvine.oeis.a343;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A343065 Side b of integer-sided primitive triangles (a, b, c) whose angle B = 2*C.
 * @author Gregory Morse
 */
public class A343065 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A343065() {
    super(Order.COMMON_SIDE, Measure.GREATER);
  }
}
