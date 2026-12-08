package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A107833 Indices of primes occurring in A107813.
 * @author Gregory Morse
 */
public class A107833 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A107833() {
    super(1, new A107813(), Functions.PRIME_PI::z);
  }
}
