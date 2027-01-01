package irvine.oeis.a330;

import java.util.ArrayDeque;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A330597 Squarefree numbers in which all substrings are squarefree.
 * @author Gregory Morse
 */
public class A330597 extends Sequence1 {

  private final ArrayDeque<Long> mQueue = new ArrayDeque<>();
  {
    mQueue.add(0L);
  }

  @Override
  public Z next() {
    while (!mQueue.isEmpty()) {
      final long n = mQueue.remove();
      for (long m = 10 * n + 1; m < 10 * n + 10; ++m) {
        // Only the suffixes containing the appended digit need checking.
        long mod = 10;
        while (mod <= m && Predicates.SQUARE_FREE.is(m % mod)) {
          mod *= 10;
        }
        if (mod > m && Predicates.SQUARE_FREE.is(m)) {
          mQueue.add(m);
        }
      }
      if (n != 0) {
        return Z.valueOf(n);
      }
    }
    return null;
  }
}
