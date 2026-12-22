package irvine.oeis.a280;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A280946 Numbers n such that n and number of proper divisors (A032741) of n are relatively prime and n is a nonprime (A018252).
 * @author Gregory Morse
 */
public class A280946 extends FilterSequence {

  /** Construct the sequence. */
  public A280946() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.GCD.z(n, Functions.SIGMA.z(0, n)
        .subtract(1)).equals(Z.valueOf(1)) && !Functions.SIGMA.z(0, n).equals(Z.valueOf(2)));
  }
}
