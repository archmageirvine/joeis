package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A248583 The least number m == 1 (mod 6) that is divisible by prime(n).
 * @author Gregory Morse
 */
public class A248583 extends LambdaSequence {

  /** Construct the sequence. */
  public A248583() {
    super(3, n ->
      new Q(Functions.PRIME.z(n).mod(Z.SIX).add(4), 6).floor().multiply(4).add(1)
        .multiply(Functions.PRIME.z(n)));
  }
}
