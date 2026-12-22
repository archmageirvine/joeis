package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A339864 Primes of the form p + sigma(p-1) for primes p.
 * @author Gregory Morse
 */
public class A339864 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A339864() {
    super(1, new A339862(), v -> v.add(Functions.SIGMA1.z(v.subtract(1))));
  }
}
