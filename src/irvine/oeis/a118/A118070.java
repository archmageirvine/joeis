package irvine.oeis.a118;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A118070 Numbers with exactly one even decimal digit.
 * @author Gregory Morse
 */
public class A118070 extends FilterSequence {

  /** Construct the sequence. */
  public A118070() {
    super(1, new A001477(), k -> {
      final int[] c = ZUtils.digitCounts(k);
      return c[0] + c[2] + c[4] + c[6] + c[8] == 1;
    });
  }
}
