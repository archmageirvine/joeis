package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A292763 Numbers m such that sigma(m)+phi(m) == 2 mod 4.
 * @author Gregory Morse
 */
public class A292763 extends FilterSequence {

  /** Construct the sequence. */
  public A292763() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(1, n).add(Functions.PHI.z(n)).mod(Z.valueOf(4)).equals(Z.valueOf(2)));
  }
}
