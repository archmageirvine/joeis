package irvine.oeis.a259;

import java.util.function.IntPredicate;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A259260 With a(1) = 1, a(n) is the smallest number not already in the sequence such that the arithmetic mean of two neighboring terms is a square.
 * @author Gregory Morse
 */
public class A259260 extends GreedyAdjacentSequence {

  private final IntPredicate mTest;

  protected A259260(final int second, final IntPredicate test) {
    super((second + 1) / 2);
    mTest = test;
  }

  /** Construct the sequence. */
  public A259260() {
    this(7, Predicates.SQUARE::is);
  }

  @Override
  protected int statistic(final int k) {
    return mTest.test(k) ? 1 : 0;
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return value(Math.addExact(last - 1, k)) != 0;
  }

  @Override
  public Z next() {
    // All terms are odd. Store j for 2*j-1, so the mean is i+j-1.
    return super.next().multiply2().subtract(1);
  }
}
