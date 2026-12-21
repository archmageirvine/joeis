package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A272872 Numbers k such that k+1 is divisible by number of divisors of k.
 * @author Gregory Morse
 */
public class A272872 extends FilterSequence {

  /** Construct the sequence. */
  public A272872() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.add(1).mod(Functions.SIGMA.z(0, n)).equals(Z.valueOf(0)));
  }
}
