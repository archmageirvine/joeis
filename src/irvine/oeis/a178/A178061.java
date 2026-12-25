package irvine.oeis.a178;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A178061 Number of distinct cycles without repeated edges on the multigraph consisting of two vertices joined by n edges.
 * @author Gregory Morse
 */
public class A178061 extends LambdaSequence {

  /** Construct the sequence. */
  public A178061() {
    this(2);
  }

  /**
   * Choose whether the starting vertex distinguishes two cycles.
   * @param divisor 2 when only the edge sequence matters, otherwise 1
   */
  protected A178061(final int divisor) {
    super(0, n -> count(n, divisor));
  }

  private static Z count(final long n, final int divisor) {
    Z total = Binomial.binomial(n, 2);
    Z falling = total.multiply2();
    for (long k = 4; k <= n; k += 2) {
      falling = falling.multiply(n - k + 1).multiply(n - k + 2);
      total = total.add(falling.divide(k).divide(divisor));
    }
    return total;
  }
}
