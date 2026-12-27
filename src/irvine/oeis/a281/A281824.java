package irvine.oeis.a281;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001358;

/**
 * A281824 Numbers that are the sum of 6 consecutive semiprimes.
 * @author Gregory Morse
 */
public class A281824 extends Sequence1 {

  private final A001358 mSemiprimes = new A001358();
  private final Deque<Z> mWindow = new ArrayDeque<>();
  private Z mSum = Z.ZERO;

  /** Construct the sequence. */
  public A281824() {
    for (int k = 0; k < 5; ++k) {
      final Z value = mSemiprimes.next();
      mWindow.addLast(value);
      mSum = mSum.add(value);
    }
  }

  @Override
  public Z next() {
    final Z value = mSemiprimes.next();
    mWindow.addLast(value);
    final Z result = mSum.add(value);
    mSum = result.subtract(mWindow.removeFirst());
    return result;
  }
}
