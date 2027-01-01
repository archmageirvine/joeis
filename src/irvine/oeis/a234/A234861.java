package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A234861 Sum of the distinct prime divisors of n^3 - 1.
 * @author Gregory Morse
 */
public class A234861 extends LambdaSequence {

  /** Construct the sequence. */
  public A234861() {
    super(1, n -> n == 1 ? Z.ZERO : Functions.SOPF.z(Z.valueOf(n).pow(3).subtract(1)));
  }
}
