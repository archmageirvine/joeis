package irvine.oeis.a274;

import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.DistinctFactorProducts;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.Sequence;
import irvine.oeis.recur.LinearRecurrence;

/**
 * A274427 Positions in A274426 of products of distinct Fibonacci numbers &gt; 1.
 * @author Gregory Morse
 */
public class A274427 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A274427() {
    this(new A274426());
  }

  /**
   * Select Fibonacci-product positions in the given merged sequence.
   * @param union merged products in increasing order
   */
  protected A274427(final Sequence union) {
    this(union, new DistinctFactorProducts(new LinearRecurrence(new long[] {1, 1}, new long[] {2, 3}), 2, 2));
  }

  /**
   * Select the positions of one monotone component in the merged sequence.
   * @param union merged products in increasing order
   * @param component component products in increasing order
   */
  protected A274427(final Sequence union, final Sequence component) {
    super(1, union, new Predicate<Z>() {
      private Z mNext = component.next();

      @Override
      public boolean test(final Z n) {
        while (mNext.compareTo(n) < 0) {
          mNext = component.next();
        }
        return mNext.equals(n);
      }
    });
  }
}
