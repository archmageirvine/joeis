package irvine.oeis.a362;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A362610 Number of integer partitions of n having a unique part of least multiplicity.
 * @author Gregory Morse
 */
public class A362610 extends Sequence0 {

  private final boolean mUnique;
  private int mN = -1;
  private Z[] mCounts = {Z.ZERO};

  protected A362610(final boolean unique) {
    mUnique = unique;
  }

  /** Construct the sequence. */
  public A362610() {
    this(true);
  }

  private static void extend(final Z[] p, final int k, final int shift) {
    // Multiply by 1 + x^shift / (1 - x^k).
    for (int i = p.length - 1; i >= shift; --i) {
      p[i] = p[i].add(p[i - shift]).subtract(p[i - k]);
    }
    for (int i = shift; i < p.length; ++i) {
      p[i] = p[i].add(p[i - k]);
    }
  }

  @Override
  public Z next() {
    if (++mN == mCounts.length) {
      final int size = 2 * mN;
      mCounts = new Z[size];
      Arrays.fill(mCounts, Z.ZERO);
      final Z[] p = new Z[size];
      final Z[] marked = new Z[size];
      for (int m = 1; m < size; ++m) {
        Arrays.fill(p, Z.ZERO);
        Arrays.fill(marked, Z.ZERO);
        p[0] = Z.ONE;
        for (int k = 1; k <= (size - 1) / m; ++k) {
          // Mark one part size of multiplicity m; other sizes may or may not tie.
          final int shift = m * k;
          final int limit = mUnique ? shift + k : shift;
          extend(marked, k, limit);
          for (int i = shift; i < size; ++i) {
            marked[i] = marked[i].add(p[i - shift]);
          }
          extend(p, k, limit);
        }
        for (int i = m; i < size; ++i) {
          mCounts[i] = mCounts[i].add(marked[i]);
        }
      }
    }
    return mCounts[mN];
  }
}
