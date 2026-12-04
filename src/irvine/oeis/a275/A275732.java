package irvine.oeis.a275;

import irvine.oeis.a019.A019565;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A275732 One-based positions of 1-digits in the factorial base representation of n are converted to primes with those indices, then multiplied together.
 * those indices, then multiplied together.
 * @author Gregory Morse
 */
public class A275732 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A275732() {
    super(0, new A019565(), new A275736());
  }
}
