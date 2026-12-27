package irvine.oeis.a214;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A214866 Numbers m such that A059175(m) = 0.
 * @author Gregory Morse
 */
public class A214866 extends Sequence1 {

  private long mN = -1;

  private static Q step(final Q t) {
    return new Q(t.num().multiply(t.den()), Functions.DIGIT_SUM.z(t.num()).add(Functions.DIGIT_SUM.z(t.den())));
  }

  private static boolean cycles(final long n) {
    Q slow = new Q(n);
    Q fast = slow;
    do {
      slow = step(slow);
      fast = step(fast);
      if (fast.isInteger()) {
        return false;
      }
      fast = step(fast);
      if (fast.isInteger()) {
        return false;
      }
    } while (!slow.equals(fast));
    return true;
  }

  @Override
  public Z next() {
    while (++mN != 0 && !cycles(mN)) {
      // Discard starts that reach an integer.
    }
    return Z.valueOf(mN);
  }
}
