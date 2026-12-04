package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.oeis.a267.A267099;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354102 a(n) = phi(A267099(n)), where A267099 is fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes, and phi is Euler totient function.
 * and 4k+3 primes, and phi is Euler totient function.
 * @author Gregory Morse
 */
public class A354102 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354102() {
    super(1, new A267099(), Functions.PHI::z);
  }
}
