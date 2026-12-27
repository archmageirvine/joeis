package irvine.oeis.a368;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A368091 Triangle read by rows. T(n, k) = Sum_{p in P(n, k)} Product_{r in p} r, where P(n, k) are the partitions of n with length k.
 * @author Gregory Morse
 */
public class A368091 extends Sequence0 {

  private Z[][] mRows = new Z[0][];
  private int mN = -1;
  private int mK;

  protected Z weight(final int part) {
    return Z.valueOf(part);
  }

  private void expand(final int size) {
    mRows = new Z[size][];
    for (int n = 0; n < size; ++n) {
      mRows[n] = new Z[n + 1];
      Arrays.fill(mRows[n], Z.ZERO);
    }
    mRows[0][0] = Z.ONE;
    for (int part = size - 1; part > 0; --part) {
      final Z w = weight(part);
      for (int n = part; n < size; ++n) {
        final Z[] prev = mRows[n - part];
        for (int k = 0; k <= (n - part) / part; ++k) {
          mRows[n][k + 1] = mRows[n][k + 1].add(prev[k].multiply(w));
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 0;
      if (++mN == mRows.length) {
        expand(mN + 1 + mN / 3);
      }
    }
    return mRows[mN][mK];
  }
}
