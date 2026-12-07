package irvine.oeis.a346;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346508 Positive integers k such that 10*k+1 is equal to the product of two integers greater than 1 and ending with 1 (A346507).
 * with 1 (A346507).
 * @author Gregory Morse
 */
public class A346508 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346508() {
    super(1, new A346507(), v -> v.divide(10));
  }
}
