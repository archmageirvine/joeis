package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A274225 Denominator of the ratio of consecutive prime gaps.
 * @author Gregory Morse
 */
public class A274225 extends LambdaSequence {

  /** Construct the sequence. */
  public A274225() {
    super(1, n ->
      new Q(Functions.PRIME.z(Z.valueOf(n).add(2)).subtract(Functions.PRIME.z(Z.valueOf(n).add(1))),
        Functions.PRIME.z(Z.valueOf(n).add(1)).subtract(Functions.PRIME.z(n))).den());
  }
}
