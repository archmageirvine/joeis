package irvine.oeis.a343;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A343066 Side c of integer-sided primitive triangles (a, b, c) whose angle B = 2*C.
 * @author Gregory Morse
 */
public class A343066 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A343066() {
    super(Order.COMMON_SIDE, Measure.LESSER);
  }
}
