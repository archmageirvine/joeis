package irvine.oeis.a351;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351479 Numbers whose sum of odd digits is twice the sum of even digits.
 * @author Gregory Morse
 */
public class A351479 extends FilterSequence {

  /** Construct the sequence. */
  public A351479() {
    super(1, new A000027(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return c[1] + 3 * c[3] + 5 * c[5] + 7 * c[7] + 9 * c[9] == 2 * (2 * c[2] + 4 * c[4] + 6 * c[6] + 8 * c[8]);
    });
  }
}
