package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230774 Number of primes less than first prime above square root of n.
 * @author Gregory Morse
 */
public class A230774 extends LambdaSequence {

  /** Construct the sequence. */
  public A230774() {
    super(1, n -> Functions.PRIME_PI.z(Functions.SQRT.z(Z.valueOf(n).subtract(1))).add(1));
  }
}
