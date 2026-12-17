package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192593 Index-list of the primes generated at A192592.
 * @author Gregory Morse
 */
public class A192593 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192593() {
    super(new A192592(), k -> Functions.PRIME_PI.z(k));
  }
}
