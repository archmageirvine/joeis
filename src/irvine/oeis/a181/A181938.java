package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A181938 Isolated primes = 1 mod 6: sandwiched by primes = 5 mod 6.
 * @author Gregory Morse
 */
public class A181938 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A181938() {
    super(1, new A181978(), k -> Functions.PRIME.z(k));
  }
}
