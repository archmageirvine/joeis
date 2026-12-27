package irvine.oeis.a186;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A186722 a(n) = numerator of Sum_{k=1..p-1} 1/k^2 for p the n-th prime.
 * @author Gregory Morse
 */
public class A186722 extends LambdaSequence {

  /** Construct the sequence. */
  public A186722() {
    super(1, n -> {
      final Z p = Functions.PRIME.z(n);
      return Rationals.SINGLETON.sum(1, p.subtract(1).longValueExact(), k -> new Q(1, Z.valueOf(k)
        .square())).num();
    });
  }
}
