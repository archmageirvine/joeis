package irvine.oeis.a207;

import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A207638 Squares that can be written as a sum of 3 distinct nonzero squares in no more than one way.
 * @author Gregory Morse
 */
public class A207638 extends Sequence1 {

  private final IntPredicate mAccept;
  private long mRoot = 0;

  /** Construct the sequence. */
  public A207638() {
    this(k -> k == 1);
  }

  /**
   * Choose the count criterion.
   * @param accept predicate on the number of representations, saturated at three
   */
  protected A207638(final IntPredicate accept) {
    mAccept = accept;
  }

  private static int representations(final long root) {
    // Divisibility by four forces all three squares to be even squares.
    final long odd = root >> Long.numberOfTrailingZeros(root);
    final long n = odd * odd;
    int count = 0;
    for (long a = 1; 3 * a * a < n; ++a) {
      final long rest = n - a * a;
      for (long b = a + 1; 2 * b * b < rest; ++b) {
        final long c2 = rest - b * b;
        final long c = Functions.SQRT.l(c2);
        if (c * c == c2 && ++count == 3) {
          return count;
        }
      }
    }
    return count;
  }

  @Override
  public Z next() {
    while (!mAccept.test(representations(++mRoot))) {
      // Search consecutive squares in increasing order.
    }
    return Z.valueOf(mRoot).square();
  }
}
