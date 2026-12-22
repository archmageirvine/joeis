package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A248150 Numbers whose sum of divisors (A000203) is divisible by 4.
 * @author Gregory Morse
 */
public class A248150 extends FilterSequence {

  /** Construct the sequence. */
  public A248150() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(Z.valueOf(4)).equals(Z.valueOf(0)));
  }
}
