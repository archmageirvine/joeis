package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161338 a(n) = (A161330(n+1) - 2)/2.
 * @author Gregory Morse
 */
public class A161338 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161338() {
    super(0, new A161330().skip(1), v -> v.subtract(2).divide2());
  }
}
