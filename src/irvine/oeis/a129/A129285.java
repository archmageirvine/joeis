package irvine.oeis.a129;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A129285 a(n) = A129151(n) / 27.
 * @author Gregory Morse
 */
public class A129285 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A129285() {
    super(0, new A129284().skip(1), v -> v);
  }
}
