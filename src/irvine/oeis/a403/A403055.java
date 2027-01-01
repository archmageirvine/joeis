package irvine.oeis.a403;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A403055 Sum of the numbers k in [1..n] such that n/gcd(n,k) is prime.
 * @author Gregory Morse
 */
public class A403055 extends LambdaSequence {

  /** Construct the sequence. */
  public A403055() {
    super(1, n -> Z.valueOf(n).multiply(Functions.SOPF.z(n).subtract(Functions.OMEGA.z(n))).divide2());
  }
}
