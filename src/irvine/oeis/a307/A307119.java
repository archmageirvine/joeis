package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307119 a(1) = 1, for n&gt;1, a(n) = dp(n-1) + dp(n) + dp(n+1), where dp(n) is the number of divisors of n less than n (A032741).
 * @author Gregory Morse
 */
public class A307119 extends LambdaSequence {

  /** Construct the sequence. */
  public A307119() {
    super(1, n ->
      ((Z.valueOf(n).subtract(1).compareTo(Z.ONE) < 0) ? Z.ZERO : Functions.SIGMA0.z(Z.valueOf(n)
        .subtract(1)).subtract(1)).add((Z.valueOf(n)
        .compareTo(Z.ONE) < 0) ? Z.ZERO : Functions.SIGMA0.z(n).subtract(1)).add((Z.valueOf(n).add(1)
        .compareTo(Z.ONE) < 0) ? Z.ZERO : Functions.SIGMA0.z(Z.valueOf(n).add(1)).subtract(1)));
  }
}
