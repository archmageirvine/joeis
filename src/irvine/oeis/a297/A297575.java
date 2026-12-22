package irvine.oeis.a297;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A297575 Numbers whose sum of divisors is divisible by 10.
 * @author Gregory Morse
 */
public class A297575 extends FilterSequence {

  /** Construct the sequence. */
  public A297575() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(1, n).mod(Z.valueOf(10)).equals(Z.valueOf(0)));
  }
}
