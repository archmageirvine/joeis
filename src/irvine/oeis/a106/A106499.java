package irvine.oeis.a106;

import irvine.oeis.CoprimeTriangleSequence;

/**
 * A106499 Ordered perimeter of primitive integer-sided triangle one of whose angles is twice another.
 * @author Gregory Morse
 */
public class A106499 extends CoprimeTriangleSequence {

  /** Construct the sequence. */
  public A106499() {
    super(Order.PERIMETER, Measure.DISTINCT_KEY);
  }
}
