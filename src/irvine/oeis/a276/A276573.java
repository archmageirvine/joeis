package irvine.oeis.a276;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A276573 The infinite trunk of least squares beanstalk: The only infinite sequence such that a(0) = 0 and a(n-1) = a(n) - least number of squares (A002828) that sum to a(n).
 * @author Gregory Morse
 */
public class A276573 extends Sequence0 {

  private final Deque<Z> mBlock = new ArrayDeque<>();
  private final boolean mReverse;
  private Z mRoot = Z.ONE;

  protected A276573(final boolean reverse) {
    mReverse = reverse;
    mBlock.add(Z.ZERO);
  }

  /** Construct the sequence. */
  public A276573() {
    this(false);
  }

  private int squares(final Z n) {
    if (n.isSquare()) {
      return 1;
    }
    if (Predicates.SUM_OF_4_SQUARES.is(n)) {
      return 4;
    }
    return Predicates.SUM_OF_2_SQUARES.is(n) ? 2 : 3;
  }

  @Override
  public Z next() {
    if (mBlock.isEmpty()) {
      // The parent map is nondecreasing and sends k^2 to k^2 - 1.
      // Thus every descending path crossing k^2 visits k^2 - 1.
      final Z lower = mRoot.square();
      mRoot = mRoot.add(1);
      for (Z k = mRoot.square().subtract(1); k.compareTo(lower) >= 0; k = k.subtract(squares(k))) {
        mBlock.add(k);
      }
    }
    return mReverse ? mBlock.removeFirst() : mBlock.removeLast();
  }
}
