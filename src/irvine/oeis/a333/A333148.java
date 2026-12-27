package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A333148 Number of compositions of n whose non-adjacent parts are weakly decreasing.
 * @author Gregory Morse
 */
public class A333148 extends Sequence0 {

  private Z[] mTerms = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      final Z[] all = new Z[size];
      final Z[] open = new Z[size];
      Arrays.fill(all, Z.ZERO);
      Arrays.fill(open, Z.ZERO);
      all[0] = Z.ONE;
      for (int k = 1; k < size; ++k) {
        // Unpaired parts and disjoint inverted adjacent pairs of unequal parts.
        for (int j = size - 1; j >= k; --j) {
          all[j] = all[j].add(open[j - k]);
        }
        for (int j = k; j < size; ++j) {
          all[j] = all[j].add(all[j - k]);
        }
        for (int j = size - 1; j >= k; --j) {
          open[j] = open[j].add(all[j - k]);
        }
      }
      mTerms = all;
    }
    return mTerms[mN];
  }
}
