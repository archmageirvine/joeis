package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.Triangle;

/**
 * Counts Carlitz compositions by weight and number of parts.
 * @author Gregory Morse
 */
public class CarlitzCompositionTriangle extends Triangle {

  /** Counting conventions for rows indexed by number of parts. */
  public enum Mode {
    /** Linear compositions. */
    LINEAR,
    /** The complement, with singletons included by convention. */
    COMPLEMENT,
    /** Rooted cyclic compositions. */
    CLOSED,
    /** Cyclic compositions modulo rotation. */
    NECKLACE
  }

  private final Mode mMode;
  private final boolean mCyclic;
  private final List<Z[]> mLinear = new ArrayList<>();
  private final List<Z[]> mProper = new ArrayList<>();

  /**
   * Construct the length-refined triangle.
   * @param mode counting convention
   */
  public CarlitzCompositionTriangle(final Mode mode) {
    setOffset(1);
    mMode = mode;
    mCyclic = mode == Mode.CLOSED || mode == Mode.NECKLACE;
    mLinear.add(new Z[] {Z.ONE});
    mProper.add(new Z[] {Z.ZERO});
    hasRAM(true);
  }

  private void append(final int n) {
    final Z[] line = new Z[n + 1];
    Arrays.fill(line, Z.ZERO);
    final Z[] closed = mCyclic ? new Z[n + 1] : null;
    if (mCyclic) {
      Arrays.fill(closed, Z.ZERO);
    }
    // At weight d*q the length-q contribution to S is (-1)^(q-1).
    // C=1/(1-S), and the proper cycle count is C*y*dS/dy-S.
    for (int q = 1; q <= n; ++q) {
      final boolean add = (q & 1) != 0;
      for (int prev = n - q; prev >= 0; prev -= q) {
        final Z[] row = mLinear.get(prev);
        for (int m = 0; m < row.length; ++m) {
          final Z count = row[m];
          if (!count.isZero()) {
            final int k = m + q;
            line[k] = add ? line[k].add(count) : line[k].subtract(count);
            if (mCyclic) {
              final Z scaled = count.multiply(q);
              closed[k] = add ? closed[k].add(scaled) : closed[k].subtract(scaled);
            }
          }
        }
      }
      if (mCyclic && n % q == 0) {
        closed[q] = add ? closed[q].subtract(1) : closed[q].add(1);
      }
    }
    mLinear.add(line);
    if (mCyclic) {
      mProper.add(closed);
    }
  }

  @Override
  protected Z compute(final int row, final int col) {
    final int n = row + 1;
    final int k = col + 1;
    if (k == 1) {
      return Z.ONE;
    }
    while (mLinear.size() <= n) {
      append(mLinear.size());
    }
    switch (mMode) {
      case COMPLEMENT:
        return Binomial.binomial(n - 1, k - 1).subtract(mLinear.get(n)[k]);
      case CLOSED:
        return mProper.get(n)[k];
      case NECKLACE:
        Z fixed = Z.ZERO;
        // A nontrivial periodic rooted word of period one is never proper.
        for (int d = 1; d < k; ++d) {
          if (n % d == 0 && k % d == 0) {
            fixed = fixed.add(mProper.get(n / d)[k / d].multiply(Functions.PHI.l(d)));
          }
        }
        return fixed.divide(k);
      default:
        return mLinear.get(n)[k];
    }
  }
}
