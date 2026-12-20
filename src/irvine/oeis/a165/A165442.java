package irvine.oeis.a165;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A165442 Start with m, repeatedly find sum of prime factors until we reach a fixed point, then compute sum of numbers in trajectory except for m and the fixed point. If the resulting sum equals m, adjoin m to the sequence.
 * @author Georg Fischer
 */
public class A165442 extends Sequence1 {

  private long mN = 1;

  @Override
  public Z next() {
    while (true) {
      long v = ++mN;
      long remaining = mN;
      while (remaining >= 0) {
        final long next = Functions.SOPFR.l(v);
        if (next == v) {
          break;
        }
        // As in the examples, include the first visit to the fixed point.
        remaining -= next;
        v = next;
      }
      if (remaining == 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
