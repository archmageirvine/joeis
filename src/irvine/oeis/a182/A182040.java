package irvine.oeis.a182;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence1;
import java.util.Arrays;

/**
 * A182040 Integers whose decimal representation consists of three distinct digits, one appearing once, one appearing twice, and one appearing three times.
 * @author Gregory Morse
 */
public class A182040 extends Sequence1 {

  private long mN = 99999;

  @Override
  public Z next() {
    // Multiplicities 1, 2, and 3 require exactly six digits.
    while (++mN < 1000000) {
      final int[] c = ZUtils.digitCounts(mN);
      Arrays.sort(c);
      if (c[6] == 0 && c[7] == 1 && c[8] == 2 && c[9] == 3) {
        return Z.valueOf(mN);
      }
    }
    return null;
  }
}
