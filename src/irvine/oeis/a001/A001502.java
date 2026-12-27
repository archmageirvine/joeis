package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a075.A075774;

/**
 * A001502 Largest number requiring n syllables in English (U.S.) - not well-defined, but the next term may be twelve millillion, too large to write down here.
 * @author Georg Fischer
 */
public class A001502 extends LambdaSequence {

  private static final A075774 SYLLABLES = new A075774();

  /** Construct the sequence. */
  public A001502() {
    this(12);
  }

  /**
   * Construct the sequence using the specified scale.
   * @param exponent power of ten denoted by trillion
   */
  protected A001502(final int exponent) {
    super(1, n -> {
      if (n < 1 || n > 3) {
        throw new UnsupportedOperationException("No fixed naming convention for larger scales");
      }
      // Hundred and the scale words through trillion take two syllables.
      // With three syllables use the largest monosyllable followed by trillion.
      final long budget = n == 3 ? 1 : n;
      for (int k = 99; k > 0; --k) {
        if (SYLLABLES.a(k).longValueExact() == budget) {
          return n == 3 ? Z.TEN.pow(exponent).multiply(k) : Z.valueOf(k);
        }
      }
      throw new IllegalStateException();
    });
  }
}
