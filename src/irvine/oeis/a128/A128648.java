package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A128648 a(n) = denominator(Sum_{k=1..n} (-1)^(k+1)/(prime(k)-1)).
 * @author Gregory Morse
 */
public class A128648 extends LambdaSequence {

  /** Construct the sequence. */
  public A128648() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(-1).pow(Z.valueOf(k).add(1)).multiply(1),
        Functions.PRIME.z(k).subtract(1))).den());
  }
}
