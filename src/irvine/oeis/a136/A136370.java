package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A136370 Numerator of 1 - Sum_{k=1..n} (-1)^(k+1)/prime(k)^2.
 * @author Gregory Morse
 */
public class A136370 extends LambdaSequence {

  /** Construct the sequence. */
  public A136370() {
    super(1, n ->
      new Q(Z.ONE).subtract(Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(-1).pow(Z.valueOf(k)
        .add(1)), Functions.PRIME.z(k).pow(2)))).num());
  }
}
