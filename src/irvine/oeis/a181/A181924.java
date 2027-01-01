package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.oeis.FilteredHeronianAreas;

/**
 * A181924 Area A of the triangles such that A, the sides, and one of the medians are integers.
 * @author Gregory Morse
 */
public class A181924 extends FilteredHeronianAreas {

  protected static long median(final long a, final long b, final long c) {
    final long m = 2 * (b * b + c * c) - a * a;
    final long r = Functions.SQRT.l(m);
    return (r & 1) == 0 && r * r == m ? r / 2 : 0;
  }

  protected A181924(final Condition condition) {
    super(condition);
  }

  /** Construct the sequence. */
  public A181924() {
    super((a, b, c, s, area) -> median(a, b, c) > 0 || median(b, c, a) > 0 || median(c, a, b) > 0);
  }
}
