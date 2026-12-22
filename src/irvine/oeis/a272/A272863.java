package irvine.oeis.a272;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A272863 Numerator of the ratio of consecutive prime gaps.
 * @author Gregory Morse
 */
public class A272863 extends LambdaSequence {

  /** Construct the sequence. */
  public A272863() {
    super(1, n ->
      new Q(Functions.PRIME.z(Z.valueOf(n).add(2)).subtract(Functions.PRIME.z(Z.valueOf(n).add(1))),
        Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n))).num());
  }
}
