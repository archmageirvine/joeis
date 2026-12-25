package irvine.oeis.a264;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.DirectSequence;

/**
 * A264082 Total number of inversions in all set partitions of [n].
 * @author Gregory Morse
 */
public class A264082 extends CachedSequence {

  /** Construct the sequence. */
  public A264082() {
    super(0, Long.class, A264082::count);
  }

  private static Z count(final DirectSequence self, final long n) {
    Z total = Z.ZERO;
    Z choose = Z.ONE;
    for (long k = 1; k <= n; ++k) {
      final Z tails = self.a(n - k).multiply2();
      final Z cross = Functions.BELL.z(n - k).multiply(k - 1).multiply(n - k);
      total = total.add(choose.multiply(tails.add(cross)));
      choose = choose.multiply(n - k).divide(k);
    }
    return total.divide2();
  }
}
