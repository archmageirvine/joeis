package irvine.oeis.a371;

import java.util.Arrays;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A371417 Triangle read by rows: T(n,k) is the number of complete compositions of n with k parts.
 * @author Gregory Morse
 */
public class A371417 extends Sequence0 {

  private int mN = -1;
  private int mK = 0;
  private Z[][] mTotal = new Z[0][];

  private void extend(final int size) {
    final Z[][] choose = new Z[size + 1][];
    mTotal = new Z[size + 1][];
    for (int n = 0; n <= size; ++n) {
      choose[n] = new Z[n + 1];
      for (int k = 0; k <= n; ++k) {
        choose[n][k] = Binomial.binomial(n, k);
      }
      mTotal[n] = new Z[n + 1];
      Arrays.fill(mTotal[n], Z.ZERO);
    }
    mTotal[0][0] = Z.ONE;
    Z[][] prev = {{Z.ONE}};
    for (int d = 1; d * (d + 1L) <= 2L * size; ++d) {
      final Z[][] next = new Z[size + 1][];
      // Insert one or more copies of the new maximum into a complete word.
      for (int n = 0; n < prev.length; ++n) {
        if (prev[n] != null) {
          for (int k = 0; k < prev[n].length; ++k) {
            if (prev[n][k] != null) {
              for (int i = 1, w = n + d; w <= size; ++i, w += d) {
                if (next[w] == null) {
                  next[w] = new Z[w + 1];
                }
                final Z t = prev[n][k].multiply(choose[k + i][i]);
                next[w][k + i] = next[w][k + i] == null ? t : next[w][k + i].add(t);
                mTotal[w][k + i] = mTotal[w][k + i].add(t);
              }
            }
          }
        }
      }
      prev = next;
    }
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      mK = 0;
      if (++mN >= mTotal.length) {
        extend(mN + 31);
      }
    }
    return mTotal[mN][mK];
  }
}
