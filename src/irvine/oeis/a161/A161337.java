package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161337 a(n) = (A161330(n+1) - 2)/3.
 * @author Gregory Morse
 */
public class A161337 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161337() {
    super(0, new A161330().skip(1), v -> v.subtract(2).divide(3));
  }
}
