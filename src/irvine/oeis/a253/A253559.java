package irvine.oeis.a253;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A253559 a(1) = 0; for n&gt;1: a(n) = A253557(n) - 1.
 * @author Gregory Morse
 */
public class A253559 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A253559() {
    super(1, new A253557(), n -> n.isZero() ? n : n.subtract(1));
  }
}
