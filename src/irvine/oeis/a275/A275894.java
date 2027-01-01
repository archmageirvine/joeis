package irvine.oeis.a275;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A275894 a(n) = A275884(n+1) - 1.
 * @author Gregory Morse
 */
public class A275894 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A275894() {
    super(0, new A275884(), v -> v.subtract(1));
  }
}
