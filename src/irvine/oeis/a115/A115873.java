package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.BoundedCarrylessSearch;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A115873 The least k &gt;= 1 for which A048720(A065621(n),k) = n*k.
 * @author Gregory Morse
 */
public class A115873 extends LambdaSequence {

  private static final A065621 MULTIPLIERS = new A065621();

  private static Z witness(final long n) {
    // Dividing the two multipliers by their common power of two does not
    // change the solutions. The odd part also gives the smaller safe bound.
    final Z a = Z.valueOf(n >>> Long.numberOfTrailingZeros(n));
    final Z limit = Z.ONE.shiftLeft(a.bitLength()).subtract(1);
    return BoundedCarrylessSearch.leastOdd(a, MULTIPLIERS.a(a), limit);
  }

  /** Construct the sequence. */
  public A115873() {
    super(1, A115873::witness);
  }
}
