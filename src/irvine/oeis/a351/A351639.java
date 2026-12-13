package irvine.oeis.a351;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A351639 Number of length n word structures with all distinct run-lengths using at most 3 symbols.
 * @author Gregory Morse
 */
public class A351639 extends Sequence0 {

  private final A008289 mPartitions = new A008289();
  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (int r = 1; (long) r * (r + 1) <= 2L * mN; ++r) {
      // Proper colorings of the path of r runs, up to renaming its colors.
      Z colorings = Z.ZERO;
      for (int k = 1; k <= Math.min(r, 3); ++k) {
        colorings = colorings.add(Functions.STIRLING2.z(r - 1, k - 1));
      }
      total = total.add(mPartitions.a(mN, r).multiply(Functions.FACTORIAL.z(r)).multiply(colorings));
    }
    return total;
  }
}
