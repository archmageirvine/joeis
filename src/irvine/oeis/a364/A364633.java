package irvine.oeis.a364;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A364633 a(n) is the smallest nonnegative number k such that prime(n) + k is divisible by n + 1.
 * @author Gregory Morse
 */
public class A364633 extends LambdaSequence {

  /** Construct the sequence. */
  public A364633() {
    super(1, n ->
      Z.valueOf(n).add(1).multiply(new Q(Functions.PRIME.z(n), Z.valueOf(n).add(1)).ceiling())
        .subtract(Functions.PRIME.z(n)));
  }
}
