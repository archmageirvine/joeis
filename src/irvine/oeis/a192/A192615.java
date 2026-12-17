package irvine.oeis.a192;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A192615 Index-list of the primes generated at A192614.
 * @author Gregory Morse
 */
public class A192615 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A192615() {
    super(new A192614(), k -> Functions.PRIME_PI.z(k));
  }
}
