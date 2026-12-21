package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A248151 Numbers n such that the sum of the divisors of n is not divisible by 4.
 * @author Gregory Morse
 */
public class A248151 extends FilterSequence {

  /** Construct the sequence. */
  public A248151() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Functions.SIGMA.z(1, n).mod(Z.valueOf(4)).equals(Z.valueOf(0)));
  }
}
