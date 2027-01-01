package irvine.oeis.a225;

import irvine.oeis.FilterPositionSequence;

/**
 * A225354 Numbers that can be written as sum of distinct squarefree divisors.
 * @author Gregory Morse
 */
public class A225354 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A225354() {
    super(1, 1, new A225245().skip(1), (k, v) -> !v.isZero());
  }
}
