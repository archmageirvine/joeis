package irvine.oeis.a347;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A347254 Positive integers k such that 10*k+6 is equal to the product of two integers ending with 4 (A347253).
 * @author Gregory Morse
 */
public class A347254 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A347254() {
    super(1, new A347253(), v -> v.divide(10));
  }
}
