package irvine.oeis.a115;

import irvine.math.MemoryFunction1;
import irvine.math.polynomial.BinaryPolynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a065.A065621;
import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.LambdaArray;

/**
 * A115872 Square array where row n gives all solutions k &gt; 0 to the cross-domain congruence n*k = A048720(A065621(n),k).
 * @author Gregory Morse
 */
public class A115872 extends LambdaArray {

  private static final A065621 MULTIPLIERS = new A065621();

  private static final class Rows extends MemoryFunction1<MemorySequence> {
    @Override
    protected MemorySequence compute(final int n) {
      final Z a = Z.valueOf(n);
      final Z b = MULTIPLIERS.a(a);
      return MemorySequence.cachedSequence(new FilterSequence(1, new A000027(), k -> a.multiply(k).equals(BinaryPolynomial.multiply(b, k))));
    }

    private Z term(final int n, final int k) {
      return get(n >>> Integer.numberOfTrailingZeros(n)).a(k - 1L);
    }
  }

  /**
   * Construct the array with the specified antidiagonal order.
   * @param direction antidiagonal direction
   */
  protected A115872(final int direction) {
    super(1, 1, 1, direction, new Rows()::term);
  }

  /** Construct the sequence. */
  public A115872() {
    this(-1);
  }
}
