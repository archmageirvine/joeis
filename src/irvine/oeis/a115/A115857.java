package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.BoundedCarrylessSearch;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a065.A065621;

/**
 * A115857 If n is a power of 2, then a(n) = n, otherwise a(n) is the smallest integer m &gt; n, for which there exists an odd number i &lt;= n^3 such that n*i = A048720(m, i), where A048720 is carryless base-2 multiplication.
 * @author Gregory Morse
 */
public class A115857 extends LambdaSequence {

  private static final A065621 UPPER = new A065621();

  /**
   * Find the first qualifying polynomial multiplier and its least witness.
   * @param n ordinary multiplier
   * @return polynomial multiplier and odd witness
   */
  public static Z[] minimum(final Z n) {
    if (n.bitCount() == 1) {
      return new Z[] {n, Z.ONE};
    }
    final Z upper = UPPER.a(n);
    final Z limit = n.pow(3);
    final Z step = Z.ONE.shiftLeft(n.getLowestSetBit() + 1);
    // Taking i = 2^bitlength(n)-1 always works for the upper endpoint.
    for (Z m = n.add(step); m.compareTo(upper) <= 0; m = m.add(step)) {
      final Z i = BoundedCarrylessSearch.leastOdd(n, m, limit);
      if (!i.isZero()) {
        return new Z[] {m, i};
      }
    }
    throw new IllegalStateException();
  }

  /** Construct the sequence. */
  public A115857() {
    super(1, n -> minimum(Z.valueOf(n))[0]);
  }
}
