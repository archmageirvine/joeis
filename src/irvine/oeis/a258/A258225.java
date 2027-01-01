package irvine.oeis.a258;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A258225 a(n) = A258083(n) / 3.
 * @author Gregory Morse
 */
public class A258225 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A258225() {
    super(1, new A258083(), v -> v.divide(3));
  }
}
