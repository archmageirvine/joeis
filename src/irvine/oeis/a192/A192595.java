package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192595 Index-list of the primes generated at A192594.
 * @author Gregory Morse
 */
public class A192595 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192595() {
    super(new A192594(), k -> Functions.PRIME_PI.z(k));
  }
}
