package irvine.oeis.a354;

import java.util.ArrayDeque;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;

/**
 * A354757 a(n) = Sum_{k = ceiling(n/2)..n-1} A354169(k).
 * @author Gregory Morse
 */
public class A354757 extends AbstractSequence {

  /** Construct the sequence. */
  public A354757() {
    super(0);
  }

  private final Sequence mA = new A354169();
  private final ArrayDeque<Z> mWindow = new ArrayDeque<>();
  private Z mSum = Z.ZERO;
  private long mN = 0;
  @Override
  public Z next() {
    final Z sum = mSum;
    final Z t = mA.next();
    if (mN > 0) {
      mWindow.addLast(t);
      mSum = mSum.add(t);
      if ((mN & 1) == 0) {
        mSum = mSum.subtract(mWindow.removeFirst());
      }
    }
    ++mN;
    return sum;
  }
}
