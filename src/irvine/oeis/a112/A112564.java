package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.a002.A002491;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.UpperLeftTriangle;

/**
 * A112564 Square array, read by ascending antidiagonals, where each row is a generalized Flavius Josephus sieve (A000960).
 * @author Gregory Morse
 */
public class A112564 extends UpperLeftTriangle {

  private final MemorySequence mMancala = MemorySequence.cachedSequence(new A002491());

  /** Construct the sequence. */
  public A112564() {
    super(0, 0, 0, 1);
  }

  @Override
  public Z matrixElement(final int c, final int n) {
    if (c == 0) {
      return Z.ONE;
    }
    if (c == 1) {
      return mMancala.a(n);
    }
    Z rank = Z.valueOf(n);
    Z divisor = Z.ONE;
    while (true) {
      final Z[] dr = rank.divideAndRemainder(divisor);
      if (dr[0].isZero()) {
        return rank.add(1);
      }
      // The quotient is unchanged across each group of c-1 passes.
      // In each group the remainder drops by the quotient.
      final Z groups = dr[1].divide(dr[0]).add(1);
      rank = rank.add(groups.multiply(dr[0]).multiply(c - 1L));
      divisor = divisor.add(groups.multiply(c));
    }
  }
}
