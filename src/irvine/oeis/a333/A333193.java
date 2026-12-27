package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A333193 Number of compositions of n whose non-adjacent parts are strictly decreasing.
 * @author Gregory Morse
 */
public class A333193 extends Sequence0 {

  private Z[] mTerms = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      final Z[] all = new Z[size];
      final Z[] singleton = new Z[size];
      Arrays.fill(all, Z.ZERO);
      Arrays.fill(singleton, Z.ZERO);
      all[0] = Z.ONE;
      // Adjoin a singleton, an adjacent duplicate pair, or an inverted pair of singletons.
      for (int k = 1; k < size; ++k) {
        for (int j = size - 1; j >= k; --j) {
          final Z prev = all[j - k];
          all[j] = all[j].add(prev).add(singleton[j - k]);
          if (j >= 2 * k) {
            all[j] = all[j].add(all[j - 2 * k]);
          }
          singleton[j] = singleton[j].add(prev);
        }
      }
      mTerms = all;
    }
    return mTerms[mN];
  }
}
