package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A234695 Primes p with prime(p) - p + 1 also prime.
 * @author Gregory Morse
 */
public class A234695 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A234695() {
    super(1, new A234852(), v -> Functions.PRIME.z(v));
  }
}
