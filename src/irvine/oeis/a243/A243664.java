package irvine.oeis.a243;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A243664 Number of 3-packed words of degree n.
 * @author Gregory Morse
 */
public class A243664 extends CachedSequence {

  /**
   * Construct the sequence for a given packing multiplicity.
   * @param r multiplicity
   */
  protected A243664(final int r) {
    super(0, Integer.class, (self, n) -> {
      Z sum = Z.ONE;
      for (int k = 1; k < n; ++k) {
        sum = sum.add(Binomial.binomial((long) r * n, (long) r * k).multiply(self.a(k)));
      }
      return sum;
    });
  }

  /** Construct the sequence. */
  public A243664() {
    this(3);
  }
}
