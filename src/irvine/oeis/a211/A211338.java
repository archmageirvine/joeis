package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A211338 Numbers k for which the number of divisors, tau(k), is congruent to 2 modulo 3.
 * @author Gregory Morse
 */
public class A211338 extends FilterSequence {

  /** Construct the sequence. */
  public A211338() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).mod(Z.valueOf(3)).equals(Z.valueOf(2)));
  }
}
