package irvine.oeis.a245;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import java.util.ArrayDeque;
import java.util.Queue;

/**
 * A245382 Primes whose product of digits is a semiprime.
 * @author Gregory Morse
 */
public class A245382 extends Sequence1 {

  private static final int[] WEIGHTS = {0, 0, 1, 1, 2, 1, 2, 1, 3, 2};

  private final Queue<Z> mPending = new ArrayDeque<>();
  {
    mPending.add(Z.ZERO);
  }

  @Override
  public Z next() {
    while (true) {
      final Z n = mPending.remove();
      int weight = 0;
      final String s = n.toString();
      for (int j = 0; j < s.length(); ++j) {
        weight += WEIGHTS[s.charAt(j) - '0'];
      }
      // Each digit contributes its number of prime factors to the product.
      final Z t = n.multiply(10);
      for (int d = 1; d <= 9; ++d) {
        if (weight + WEIGHTS[d] <= 2) {
          mPending.add(t.add(d));
        }
      }
      if (weight == 2 && n.isProbablePrime()) {
        return n;
      }
    }
  }
}
