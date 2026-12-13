package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.BoundedCarrylessSearch;
import irvine.oeis.LambdaSequence;

/**
 * A115861 Number of integers m in range 1 .. n-1, such that there exists at least one such i in range 1 .. n^3 for which m*i = A048720(n, i), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115861 extends LambdaSequence {

  private static Z count(final long n) {
    final Z poly = Z.valueOf(n);
    final Z limit = poly.pow(3);
    final Z low = Z.ONE.shiftLeft(poly.getLowestSetBit());
    final Z step = low.multiply2();
    long count = 0;
    for (Z m = low; m.compareTo(poly) < 0; m = m.add(step)) {
      if (!BoundedCarrylessSearch.leastOdd(m, poly, limit).isZero()) {
        ++count;
      }
    }
    return Z.valueOf(count);
  }

  /** Construct the sequence. */
  public A115861() {
    super(1, A115861::count);
  }
}
