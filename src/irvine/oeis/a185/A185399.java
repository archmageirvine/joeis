package irvine.oeis.a185;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.oeis.LambdaSequence;

/**
 * A185399 As p runs through the primes, sequence gives denominator of Sum_{k=1..p-1} 1/k.
 * @author Gregory Morse
 */
public class A185399 extends LambdaSequence {

  /** Construct the sequence. */
  public A185399() {
    super(1, n ->
      Rationals.SINGLETON.sum(1, Functions.PRIME.z(n).subtract(1).longValueExact(), k -> new Q(1,
        k)).den());
  }
}
