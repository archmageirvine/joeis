package irvine.oeis.a343;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A343063 Primitive triples (a, b, c) for integer-sided triangles whose angle B = 2*C.
 * @author Gregory Morse
 */
public class A343063 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A343063() {
    super(Order.COMMON_SIDE, Measure.TRIPLE);
  }
}
