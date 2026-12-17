package irvine.oeis.a158;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a155.A155024;

/**
 * A158715 Smallest prime with n distinct nonprime decimal digits.
 * @author Georg Fischer
 */
public class A158715 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param largest select the largest rather than the smallest
   * @param emirp restrict to emirps
   */
  protected A158715(final boolean largest, final boolean emirp) {
    super(2, FINITE, new Z[0]);
    final Z[] best = new Z[7];
    for (final Z p : new A155024().getInitTerms()) {
      final int n = Functions.DIGIT_LENGTH.i(p);
      if (largest || best[n] == null) {
        final Z r = Functions.REVERSE.z(p);
        if (!emirp || (!p.equals(r) && r.isProbablePrime())) {
          best[n] = p;
        }
      }
    }
    for (int k = 2; k < best.length; ++k) {
      add(best[k] == null ? Z.ZERO : best[k]);
    }
  }

  /** Construct the sequence. */
  public A158715() {
    this(false, false);
  }
}
