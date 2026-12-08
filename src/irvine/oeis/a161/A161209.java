package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161209 a(n) = A161207(n+1)/2.
 * @author Gregory Morse
 */
public class A161209 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161209() {
    super(1, new A161207().skip(1), v -> v.divide2());
  }
}
