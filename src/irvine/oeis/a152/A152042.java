package irvine.oeis.a152;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.cons.RapidRationalSum;

/**
 * A152042 Decimal expansion of an "almost Pi" BBP type solution in base 24: the sum of (21/(6 n + 1) + 15/(12 n + 1) - 9/(12 n + 5) + 30/(12 n + 7) - 1/(4 n + 1))/(12 * 24^n) over all n &gt;= 0.
 * @author Gregory Morse
 */
public class A152042 extends RapidRationalSum {

  /** Construct the sequence. */
  public A152042() {
    super(1, 0, 0, k -> new Q(21, 6L * k + 1).add(new Q(15, 12L * k + 1)).subtract(new Q(9, 12L * k + 5))
      .add(new Q(30, 12L * k + 7)).subtract(new Q(1, 4L * k + 1)).divide(Z.valueOf(24).pow(k).multiply(12)));
  }
}
