package irvine.oeis.a254;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A254328 Numbers k such that all x^2 mod k are squares (including 0 and 1).
 * @author Georg Fischer, Gregory Morse
 */
public class A254328 extends FiniteSequence {

  A254328(final boolean primePower) {
    super(1, FINITE, new Z[0]);
    // For n > 36, 6^2 is not a prime power mod n. For n >= 400, the
    // interval [1.25 sqrt(n), 1.4 sqrt(n)] contains consecutive integers.
    // There sqrt(x^2-n) has derivative strictly between 1 and 2, so the
    // two corresponding residues cannot both be squares.
    for (int n = 1; n <= (primePower ? 36 : 399); ++n) {
      boolean ok = true;
      for (int x = 1; x <= n / 2; ++x) {
        final int r = x * x % n;
        if (r > 1 && (primePower ? Functions.OMEGA.i(r) != 1 : !Z.valueOf(r).isSquare())) {
          ok = false;
          break;
        }
      }
      if (ok) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A254328() {
    this(false);
  }
}
