package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107834 Indices of primes occurring in A107814.
 * @author Gregory Morse
 */
public class A107834 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107834() {
    super(1, new A107814(), Functions.PRIME_PI::z);
  }
}
