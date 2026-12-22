package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.a267.A267099;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A354193 a(n) = 1 if A267099(n) is equal to n, otherwise 0. Here A267099 is fully multiplicative involution swapping the positions of 4k+1 and 4k+3 primes.
 * @author Gregory Morse
 */
public class A354193 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A354193() {
    super(1, new A267099(), (n, v) -> v.equals(Z.valueOf(n)) ? Z.ONE : Z.ZERO);
  }
}
