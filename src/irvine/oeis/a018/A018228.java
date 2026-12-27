package irvine.oeis.a018;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A018228 Numbers k such that normalizer of Gamma_0(k) is triangle group (2,3,inf).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A018228 extends FiniteSequence {

  // By Akbas and Singerman (Glasgow Math. J. 32, Eq. (3)), conjugating by
  // z -> hz gives Gamma_0(m)+ for m = N/h^2, h maximal with h | 24, h^2 | N.
  // The triangular levels 1, 2, 3, 4 have signatures (2,q,infinity) for
  // q = 3, 4, 6, infinity. Restoring h^2, level 4 can duplicate level 1.
  private static TreeSet<Z> levels(final int first, final int last) {
    final TreeSet<Z> res = new TreeSet<>();
    for (int h = 1; h <= 24; ++h) {
      if (24 % h == 0) {
        for (int m = first; m <= last; ++m) {
          res.add(Z.valueOf(m * h * h));
        }
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param first least reduced level
   * @param last greatest reduced level
   */
  protected A018228(final int first, final int last) {
    super(1, FINITE, levels(first, last));
  }

  /** Construct the sequence. */
  public A018228() {
    this(1, 1);
  }
}
