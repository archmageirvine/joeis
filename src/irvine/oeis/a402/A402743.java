package irvine.oeis.a402;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A402743 Positive integers k for which x^k == x + k (mod 9) is solvable, yet no positive integer m satisfies A007953(m^k) = m + k.
 * @author Sean A. Irvine
 */
public class A402743 extends Sequence1 {

  private int mN = 0;

  /**
   * Compute a^k modulo 9.
   * @param a base
   * @param k exponent
   * @return residue modulo 9
   */
  private long powMod9(final long a, final long k) {
    long v = 1;
    for (long j = 0; j < k; ++j) {
      v = (v * a) % 9;
    }
    return v;
  }

  /**
   * Test whether k is admissible.
   * @param k candidate
   * @return true if k belongs to the sequence
   */
  private boolean isAdmissible(final long k) {
    // Find the admissible residues modulo 9.
    final boolean[] residues = new boolean[9];
    boolean found = false;
    for (int r = 0; r < 9; ++r) {
      if ((powMod9(r, k) - r - k) % 9 == 0) {
        residues[r] = true;
        found = true;
      }
    }

    if (!found) {
      return false;
    }

    // Determine the search bound.
    int d = 1;
    long p = 1;
    while (p <= k * (9L * d - 1)) {
      ++d;
      p *= 10;
    }

    final long end = k * (9L * (d - 1) - 1);
    // Exhaustively check all admissible m.
    for (int r = 0; r < 9; ++r) {
      if (!residues[r]) {
        continue;
      }
      for (long m = r == 0 ? 9 : r; m <= end; m += 9) {
        final Z power = Z.valueOf(m).pow(k);
        if (Functions.DIGIT_SUM.i(power) == m + k) {
          return false;
        }
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      if (isAdmissible(mN)) {
        return Z.valueOf(mN);
      }
    }
  }
}
