package irvine.oeis.a322;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a321.A321878;

/**
 * A322304 Total number of colors in all partitions of n into colored blocks of equal parts, such that all colors from a given set are used and the colors are introduced in increasing order.
 * from a given set are used and the colors are introduced in increasing order.
 * @author Gregory Morse
 */
public class A322304 extends LambdaSequence {

  /** Construct the sequence. */
  public A322304() {
    this(new A321878());
  }

  private A322304(final A321878 table) {
    super(0, n -> count(table, n));
  }

  private static Z count(final A321878 table, final long n) {
    Z sum = Z.ZERO;
    for (long k = 1; k * (k + 1) / 2 <= n; ++k) {
      sum = sum.add(table.a(n, k).multiply(k));
    }
    return sum;
  }
}
