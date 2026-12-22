package irvine.oeis.a306;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A306298 Numbers k such that k^2-1 is divisible by exactly two distinct primes.
 * @author Gregory Morse
 */
public class A306298 extends FilterSequence {

  /** Construct the sequence. */
  public A306298() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.OMEGA.z(n.pow(2).subtract(1)).equals(Z.valueOf(2)));
  }
}
