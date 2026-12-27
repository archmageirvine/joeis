package irvine.oeis.a090;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090836 Numbers k such that 6*k+5, 6*k+11, 6*k+17, 6*k+23 are consecutive primes.
 * @author Gregory Morse
 */
public class A090836 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090836() {
    super(1, new A090834(), p -> p.divide(6));
  }
}
