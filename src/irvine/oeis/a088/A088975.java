package irvine.oeis.a088;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A088975 Breadth-first traversal of the Collatz tree, with the odd child of each node traversed prior to its even child. If the Collatz 3n+1 conjecture is true, this is a permutation of all positive integers.
 * @author Gregory Morse
 */
public class A088975 extends Sequence0 {

  private final Queue<Z> mQueue = new ArrayDeque<>();
  private final boolean mOddFirst;

  /**
   * Construct the traversal.
   * @param oddFirst visit the odd child first
   */
  protected A088975(final boolean oddFirst) {
    mOddFirst = oddFirst;
    mQueue.add(Z.ONE);
  }

  /** Construct the sequence. */
  public A088975() {
    this(true);
  }

  @Override
  public Z next() {
    final Z n = mQueue.remove();
    if (!mOddFirst) {
      mQueue.add(n.multiply2());
    }
    if (n.mod(6) == 4 && !n.equals(Z.FOUR)) {
      mQueue.add(n.subtract(1).divide(3));
    }
    if (mOddFirst) {
      mQueue.add(n.multiply2());
    }
    return n;
  }
}
