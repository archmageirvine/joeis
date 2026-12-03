package irvine.oeis.a324;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A324298 Positive integers k such that 10*k+6 is equal to the product of two integers ending with 6 (A324297).
 * @author Gregory Morse
 */
public class A324298 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A324298() {
    super(1, new A324297(), v -> v.divide(10));
  }
}
