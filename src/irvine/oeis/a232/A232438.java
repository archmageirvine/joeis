package irvine.oeis.a232;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.UnionSequence;
import irvine.oeis.a000.A000290;
import irvine.oeis.a001.A001105;

/**
 * A232438 Squares or double-squares that are the sum of two distinct nonzero squares in exactly one way.
 * @author Gregory Morse
 */
public class A232438 extends FilterSequence {

  private static boolean unique(final Z value) {
    final long n = value.longValueExact();
    int count = 0;
    for (long a = 1; 2 * a * a < n; ++a) {
      final long b2 = n - a * a;
      final long b = Functions.SQRT.l(b2);
      if (b * b == b2 && ++count > 1) {
        return false;
      }
    }
    return count == 1;
  }

  /** Construct the sequence. */
  public A232438() {
    super(1, new UnionSequence(new A000290(), new A001105()), A232438::unique);
  }
}
