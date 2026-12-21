package irvine.oeis.a093;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A093493 Define the total divisor symmetry of a number n to be the number of values r takes such that n-r and n+r have the same number of divisors. Sequence contains the total divisor symmetry of n.
 * @author Gregory Morse
 */
public class A093493 extends LambdaSequence {

  /** Construct the sequence. */
  public A093493() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(),
        r -> Functions.SIGMA0.z(Z.valueOf(n).subtract(r)).equals(Functions.SIGMA0.z(Z.valueOf(n)
        .add(r))) ? Z.ONE : Z.ZERO));
  }
}
