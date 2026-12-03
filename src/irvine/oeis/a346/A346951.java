package irvine.oeis.a346;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A346951 Nonnegative integers k such that 10*k+9 is equal to the product of two integers ending with 3 (A346950).
 * @author Gregory Morse
 */
public class A346951 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A346951() {
    super(1, new A346950(), v -> v.divide(10));
  }
}
