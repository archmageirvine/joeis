package irvine.oeis.a343;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A343064 Side a of primitive integer-sided triangles (a, b, c) whose angle B = 2*C.
 * @author Gregory Morse
 */
public class A343064 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A343064() {
    super(Order.COMMON_SIDE, Measure.COMMON);
  }
}
