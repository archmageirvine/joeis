package irvine.oeis.a333;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A333192 Number of compositions of n with strictly increasing run-lengths.
 * @author Gregory Morse
 */
public class A333192 extends Sequence0 {

  private Z[] mTerms = {Z.ONE};
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      final Z[][] ending = new Z[size][];
      for (int n = 0; n < size; ++n) {
        ending[n] = new Z[n + 1];
        Arrays.fill(ending[n], Z.ZERO);
      }
      final Z[] total = new Z[size];
      Arrays.fill(total, Z.ZERO);
      total[0] = Z.ONE;
      for (int length = 1; length < size; ++length) {
        // A downward total sweep allows the new run length only once.
        for (int n = size - 1; n >= length; --n) {
          for (int part = 1; part <= n / length; ++part) {
            final int rest = n - length * part;
            final Z gain = part > rest ? total[rest] : total[rest].subtract(ending[rest][part]);
            ending[n][part] = ending[n][part].add(gain);
            total[n] = total[n].add(gain);
          }
        }
      }
      mTerms = total;
    }
    return mTerms[mN];
  }
}
