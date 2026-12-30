package irvine.oeis.a141;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.function.LongBinaryOperator;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A141204 Let sequences X and Y consist of the least positive integers such that 2X+Y is the complement of X and X+Y is the complement of Y, starting with X(1)=1 and Y(1)=1; then this sequence equals X, while 2X+Y=A141205, Y=A141206 and X+Y=A141207.
 * @author Gregory Morse
 */
public class A141204 extends Sequence1 {

  private final Queue<Long> mNotX = new ArrayDeque<>();
  private final Queue<Long> mNotY = new ArrayDeque<>();
  private final LongBinaryOperator mResult;
  private long mX = 0;
  private long mY = 0;

  /**
   * Select a function of the complementary pair.
   * @param result output function
   */
  protected A141204(final LongBinaryOperator result) {
    mResult = result;
  }

  /** Construct the sequence. */
  public A141204() {
    this((x, y) -> x);
  }

  private long advance(final long n, final Queue<Long> excluded) {
    long k = n + 1;
    while (!excluded.isEmpty() && excluded.peek() == k) {
      excluded.remove();
      ++k;
    }
    return k;
  }

  @Override
  public Z next() {
    mX = advance(mX, mNotX);
    mY = advance(mY, mNotY);
    mNotX.add(2 * mX + mY);
    mNotY.add(mX + mY);
    return Z.valueOf(mResult.applyAsLong(mX, mY));
  }
}
