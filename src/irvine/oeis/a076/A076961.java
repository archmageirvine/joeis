package irvine.oeis.a076;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A076961 Smallest multiple of n with prime(n) divisors, or 0 if no such number exists.
 * @author Gregory Morse
 */
public class A076961 extends LambdaSequence {

  /** Construct the sequence. */
  public A076961() {
    // A prime divisor count forces a single prime raised to p - 1.
    super(1, n -> n == 1 ? Z.TWO : Functions.OMEGA.i(n) == 1
      ? Functions.LPF.z(n).pow(Functions.PRIME.z(n).subtract(1)) : Z.ZERO);
  }
}
