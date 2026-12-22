package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A354038 Numbers k such that sum of the proper divisors of k is a multiple of 4.
 * @author Gregory Morse
 */
public class A354038 extends FilterSequence {

  /** Construct the sequence. */
  public A354038() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).subtract(n).mod(Z.valueOf(4)).equals(Z.valueOf(0)));
  }
}
