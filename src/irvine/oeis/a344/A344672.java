package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A344672 a(n) = Sum_{primes p &lt;=n} phi(floor(n/p)).
 * @author Gregory Morse
 */
public class A344672 extends LambdaSequence {

  /** Construct the sequence. */
  public A344672() {
    super(1, n -> {
      Z sum = Z.ZERO;
      for (long p = 2; p <= n; p = Functions.NEXT_PRIME.l(p)) {
        sum = sum.add(Functions.PHI.z(n / p));
      }
      return sum;
    });
  }
}
