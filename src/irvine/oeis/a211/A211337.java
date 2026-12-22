package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A211337 Numbers k for which the number of divisors, tau(k), is congruent to 1 modulo 3.
 * @author Gregory Morse
 */
public class A211337 extends FilterSequence {

  /** Construct the sequence. */
  public A211337() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).mod(Z.valueOf(3)).equals(Z.valueOf(1)));
  }
}
