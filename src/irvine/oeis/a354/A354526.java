package irvine.oeis.a354;

import irvine.oeis.FilterPositionSequence;

/**
 * A354526 Numbers k such that A354512(k) &lt; omega(k); complement of A354525.
 * @author Gregory Morse
 */
public class A354526 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A354526() {
    super(1, 1, new A354527(), n -> !n.isZero());
  }
}
