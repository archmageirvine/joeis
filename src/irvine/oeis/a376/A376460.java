package irvine.oeis.a376;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a108.A108625;

/**
 * A376460 a(n) = Sum_{k = 0..n} (-1)^(n+k)*binomial(n, k)*binomial(n+k, k)^2*A108625(n, k).
 * @author Gregory Morse
 */
public class A376460 extends LambdaSequence {

  private A376460(final int shift, final boolean alternating, final DirectSequence ball) {
    super(0, n -> n == 0 ? Z.ONE : Integers.SINGLETON.sum(0, n, k -> {
      final Z b = Binomial.binomial(n, k);
      // Use the antidiagonal index since LambdaArray.a(n, k) excludes k > n.
      final long d = n + shift + k;
      return Binomial.binomial(n + k, k).square().multiply(ball.a(d * (d + 1) / 2 + k))
        .multiply(alternating ? b.multiply(((n + k) & 1) == 0 ? 1 : -1) : b.square());
    }));
  }

  protected A376460(final int shift, final boolean alternating) {
    this(shift, alternating, DirectSequence.create(new A108625()));
  }

  /** Construct the sequence. */
  public A376460() {
    this(0, true);
  }
}
