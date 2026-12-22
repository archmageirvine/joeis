package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a267.A267099;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354188 a(n) = 1 if phi(A267099(n)) is equal to phi(n), and 0 otherwise. Here A267099 is fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes, and phi is Euler totient function.
 * @author Gregory Morse
 */
public class A354188 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354188() {
    super(1, new A267099(), (n, v) -> Functions.PHI.z(v).equals(Functions.PHI.z(n)) ? Z.ONE : Z.ZERO);
  }
}
