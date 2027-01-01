package irvine.oeis.a225;

import irvine.oeis.FilterPositionSequence;

/**
 * A225353 Numbers having no partition into distinct squarefree divisors.
 * @author Gregory Morse
 */
public class A225353 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A225353() {
    super(1, 1, new A225245().skip(1), (k, v) -> v.isZero());
  }
}
