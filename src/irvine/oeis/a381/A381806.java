package irvine.oeis.a381;

import irvine.oeis.FilterPositionSequence;

/**
 * A381806 Numbers that cannot be written as a product of squarefree numbers with distinct sums of prime indices.
 * @author Gregory Morse
 */
public class A381806 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A381806() {
    super(1, 1, new A381633(), k -> k.isZero());
  }
}
