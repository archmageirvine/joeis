package irvine.oeis.a376;

import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376425 Numbers whose adjacent digits differ by at most 1 modulo 10.
 * @author Gregory Morse
 */
public class A376425 extends Sequence1 {

  private final PriorityQueue<Z> mQueue = new PriorityQueue<>();

  {
    for (long d = 0; d < 10; ++d) {
      mQueue.add(Z.valueOf(d));
    }
  }

  @Override
  public Z next() {
    final Z n = mQueue.remove();
    if (!n.isZero()) {
      final long d = n.mod(10);
      final Z base = n.multiply(10);
      mQueue.add(base.add((d + 9) % 10));
      mQueue.add(base.add(d));
      mQueue.add(base.add((d + 1) % 10));
    }
    return n;
  }
}
