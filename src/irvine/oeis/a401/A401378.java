package irvine.oeis.a401;

import irvine.math.z.Z;
import irvine.oeis.a256.A256617;

/**
 * A401378 Square numbers, other than prime powers, whose distinct prime factors are consecutive primes.
 * @author Gregory Morse
 */
public class A401378 extends A256617 {

  /** Construct the sequence. */
  public A401378() {
    super(true);
  }

  @Override
  public Z next() {
    return super.next().square();
  }
}
