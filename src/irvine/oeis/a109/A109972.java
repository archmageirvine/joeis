package irvine.oeis.a109;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A109972 Diagonal sums of number triangle A109970.
 * @author Gregory Morse
 */
public class A109972 extends LambdaSequence {

  /** Construct the sequence. */
  public A109972() {
    super(0, n -> n == 0 ? Z.ONE
      : Rationals.SINGLETON.sum(1, n / 2, k -> new Q(Binomial.binomial(3 * n - 4 * k - 1, n - 2 * k)
      .multiply(k), Z.valueOf(n - k))).toZ());
  }
}
