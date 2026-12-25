package irvine.oeis.a152;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000587;

/**
 * A152525 a(n) is the number of unordered pairs of disjoint set partitions of an n-element set.
 * @author Gregory Morse
 */
public class A152525 extends LambdaSequence {

  /** Construct the sequence. */
  public A152525() {
    super(0, A152525::disjoint);
  }

  private static final DirectSequence SIGNED = DirectSequence.forceCreate(0, new A000587());

  private static Z disjoint(final long n) {
    Z total = Z.ZERO;
    for (long k = 0; k <= n; ++k) {
      total = total.add(Binomial.binomial(n, k).multiply(SIGNED.a(n - k)).multiply(Binomial.binomial(Functions.BELL.z(k), 2)));
    }
    return total;
  }
}
