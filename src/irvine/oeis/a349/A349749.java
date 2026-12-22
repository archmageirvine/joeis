package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A349749 Odd numbers k for which the 3-adic valuation of sigma(k) is equal to the 3-adic valuation of k, where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A349749 extends FilterSequence {

  /** Construct the sequence. */
  public A349749() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      Functions.VALUATION.z(Functions.SIGMA.z(1, n), Z.valueOf(3)).equals(Functions.VALUATION.z(n,
        Z.valueOf(3))));
  }
}
