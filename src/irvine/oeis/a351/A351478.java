package irvine.oeis.a351;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A351478 Numbers whose sum of even digits is twice the sum of odd digits.
 * @author Gregory Morse
 */
public class A351478 extends FilterSequence {

  /** Construct the sequence. */
  public A351478() {
    super(1, new A000027(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return 2 * c[2] + 4 * c[4] + 6 * c[6] + 8 * c[8] == 2 * (c[1] + 3 * c[3] + 5 * c[5] + 7 * c[7] + 9 * c[9]);
    });
  }
}
