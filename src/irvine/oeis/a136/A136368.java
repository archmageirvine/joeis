package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A136368 Numerator of Sum_{k=1..n} (-1)^(k+1)/prime(k)^2.
 * @author Gregory Morse
 */
public class A136368 extends LambdaSequence {

  /** Construct the sequence. */
  public A136368() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(Z.valueOf(-1).pow(Z.valueOf(k).add(1)),
        Functions.PRIME.z(k).pow(2))).num());
  }
}
