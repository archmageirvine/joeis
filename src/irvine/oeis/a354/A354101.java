package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.a267.A267099;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354101 a(n) = phi(A267099(n)) - phi(n), where A267099 is fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes, and phi is Euler totient function.
 * @author Gregory Morse
 */
public class A354101 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354101() {
    super(1, new A267099(), (n, v) -> Functions.PHI.z(v).subtract(Functions.PHI.z(n)));
  }
}
