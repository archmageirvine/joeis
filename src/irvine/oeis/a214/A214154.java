package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A214154 Number of ways to represent 2n as the sum of two distinct k-almost primes: #{m&lt;n | A001222(m)=A001222(2n-m)}.
 * @author Gregory Morse
 */
public class A214154 extends LambdaSequence {

  /** Construct the sequence. */
  public A214154() {
    super(1, n ->
      Integers.SINGLETON.sum(2, Z.valueOf(n).subtract(1).longValueExact(),
        m -> Functions.BIG_OMEGA.z(m).equals(Functions.BIG_OMEGA.z(Z.TWO.multiply(n)
        .subtract(m))) ? Z.ONE : Z.ZERO));
  }
}
