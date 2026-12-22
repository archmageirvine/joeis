package irvine.oeis.a349;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A349750 Odd numbers k such that sigma(k) == k (mod 3), where sigma is the sum of divisors function.
 * @author Gregory Morse
 */
public class A349750 extends FilterSequence {

  /** Construct the sequence. */
  public A349750() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n -> Functions.SIGMA.z(1, n).subtract(n).mod(Z.valueOf(3)).equals(Z.valueOf(0)));
  }
}
