package irvine.oeis.a261;

import irvine.oeis.Combiner;

/**
 * A261230 a(n) = A261236(n) - A261237(n).
 * @author Gregory Morse
 */
public class A261230 extends Combiner {

  /** Construct the sequence. */
  public A261230() {
    super(0, new A261236(), new A261237(), SUBTRACT);
  }
}
