package irvine.oeis.a057;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;
import irvine.oeis.a002.A002262;

/**
 * A057945 Number of triangular numbers needed to represent n with greedy algorithm.
 * @author Sean A. Irvine
 */
public class A057945 extends CachedSequence {

  private final A002262 mPredecessor = new A002262();

  /** Construct the sequence. */
  public A057945() {
    super(0);
  }

  @Override
  protected Z compute(final Z n) {
    return n.isZero() ? Z.ZERO : a(mPredecessor.a(n)).add(1);
  }
}
