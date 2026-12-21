package irvine.oeis.a119;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A119890 Prime duet leaders: largest number of a prime duet.
 * @author Gregory Morse
 */
public class A119890 extends Sequence1 {

  private final Queue<Z> mQueue = new ArrayDeque<>();

  /** Construct the sequence. */
  public A119890() {
    for (int k = 1; k <= 6; ++k) {
      mQueue.add(Z.valueOf(k));
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mQueue.remove();
      final int s = Functions.DIGIT_SUM.i(p);
      // A prefix with sum 7 can only be extended by zeros.
      if (s < 7) {
        final Z t = p.multiply(10);
        for (int k = 0; k <= 7 - s; ++k) {
          mQueue.add(t.add(k));
        }
      }
      if (p.compareTo(Z.TEN) > 0 && (s == 2 || s == 5 || s == 7) && p.isProbablePrime()) {
        return p;
      }
    }
  }
}
