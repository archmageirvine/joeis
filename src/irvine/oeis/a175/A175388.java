package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175388 Numbers n such that the sum of the divisors of n is semiprime.
 * @author Gregory Morse
 */
public class A175388 extends FilterSequence {

  /** Construct the sequence. */
  public A175388() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(Functions.SIGMA.z(1, n)).equals(Z.valueOf(2)));
  }
}
