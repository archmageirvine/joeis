package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192597 Index-list of the primes generated at A192596.
 * @author Gregory Morse
 */
public class A192597 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192597() {
    super(new A192596(), k -> Functions.PRIME_PI.z(k));
  }
}
