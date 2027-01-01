package irvine.oeis.a336;

import irvine.math.z.ZUtils;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A336797 Numbers, not divisible by 3, whose squares have exactly 4 nonzero digits in base 3.
 * @author Gregory Morse
 */
public class A336797 extends FilterSequence {

  /** Construct the sequence. */
  public A336797() {
    super(1, new A000027(), k -> {
      final int[] c = ZUtils.digitCounts(k.square(), 3);
      return k.mod(3) != 0 && c[1] + c[2] == 4;
    });
  }
}
