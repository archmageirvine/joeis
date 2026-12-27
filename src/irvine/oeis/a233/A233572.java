package irvine.oeis.a233;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import java.util.PriorityQueue;

/**
 * A233572 In balanced ternary notation, if prepending same numbers of zeros, reverse digits of a(n) equals to -a(n).
 * @author Gregory Morse
 */
public class A233572 extends Sequence1 {

  private final Sequence mCore = new A233571();
  private final PriorityQueue<Z> mQueue = new PriorityQueue<>();
  private Z mNext = mCore.next();

  @Override
  public Z next() {
    final Z v;
    if (mQueue.isEmpty() || mNext.compareTo(mQueue.peek()) < 0) {
      v = mNext;
      mNext = mCore.next();
    } else {
      v = mQueue.remove();
    }
    if (!v.isZero()) {
      mQueue.add(v.multiply(3));
    }
    return v;
  }
}
