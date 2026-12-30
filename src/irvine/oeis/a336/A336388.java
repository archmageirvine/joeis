package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336388 Number of prime divisors of sigma(n) that divide n; a(1) = 0.
 * @author Gregory Morse
 */
public class A336388 extends LambdaSequence {

  /** Construct the sequence. */
  public A336388() {
    super(1, n -> Functions.OMEGA.z(Functions.SIGMA1.z(n).gcd(Z.valueOf(n))));
  }
}
