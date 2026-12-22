package irvine.oeis.a141;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A141676 Numbers k such that (sigma_0(k) * PrimePi(k)) == 0 (mod 8).
 * @author Gregory Morse
 */
public class A141676 extends FilterSequence {

  /** Construct the sequence. */
  public A141676() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).multiply(Functions.PRIME_PI.z(n)).mod(Z.valueOf(8)).equals(Z.valueOf(0)));
  }
}
