package irvine.oeis.a128;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.LambdaSequence;

/**
 * A128646 a(n) = denominator(Sum_{k=1..n} 1/(prime(k)-1)).
 * @author Gregory Morse
 */
public class A128646 extends LambdaSequence {

  /** Construct the sequence. */
  public A128646() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, n, k -> new Q(1, Functions.PRIME.z(k).subtract(1))).den());
  }
}
