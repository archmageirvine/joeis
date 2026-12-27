package irvine.oeis.a261;

import irvine.oeis.Combiner;

/**
 * A261236 a(n) = A261234(n) - A261237(n).
 * @author Gregory Morse
 */
public class A261236 extends Combiner {

  /** Construct the sequence. */
  public A261236() {
    super(0, new A261234(), new A261237(), SUBTRACT);
  }
}
