package irvine.oeis.a341;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A341038 a(n) = Sum_{i+j&lt;=m+1} d_i * d_j, where d_1 &lt; ... &lt; d_m are the divisors of n.
 * @author Gregory Morse
 */
public class A341038 extends LambdaSequence {

  /**
   * Construct the sequence.
   * @param upper sum over pairs whose product is at least n
   */
  protected A341038(final boolean upper) {
    super(1, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      Z partial = Z.ZERO;
      Z sum = Z.ZERO;
      for (int i = 0; i < d.length; ++i) {
        partial = partial.add(d[upper ? d.length - 1 - i : i]);
        sum = sum.add(partial.multiply(d[upper ? i : d.length - 1 - i]));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A341038() {
    this(false);
  }
}
