package irvine.oeis.a054;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A054736 Smallest losing position after your opponent has taken k stones in a variation of "Fibonacci Nim".
 * @author Gregory Morse
 */
public class A054736 extends Sequence1 {

  private final Deque<Z> mBasis = new ArrayDeque<>();
  private Z mPosition = Z.ONE;
  private Z mLimit = Z.ONE;

  @Override
  public Z next() {
    while (true) {
      // Generalized Fibonacci basis: add the least previous term at least a third of the current one.
      mBasis.addLast(mPosition);
      while (mBasis.getFirst().multiply(3).compareTo(mPosition) < 0) {
        mBasis.removeFirst();
      }
      mPosition = mPosition.add(mBasis.getFirst());
      final Z limit = mPosition.add(2).divide(3);
      if (limit.compareTo(mLimit) > 0) {
        mLimit = limit;
        return mPosition;
      }
    }
  }
}
