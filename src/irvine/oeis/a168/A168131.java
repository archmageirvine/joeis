package irvine.oeis.a168;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A168131 Number of squares and rectangles that are created at the n-th stage in the corner toothpick structure (see A152980, A153006).
 * @author Gregory Morse
 */
public class A168131 extends CachedSequence {

  /** Construct the sequence. */
  public A168131() {
    super(0, Long.class, (self, n) -> {
      if (n <= 3) {
        return Z.valueOf(Math.max(0, n - 1));
      }
      final long power = Long.highestOneBit(n);
      final long i = n - power;
      return i == 0 ? Z.valueOf(power / 2 - 1)
        : self.a(i).multiply2().add(self.a(i + 1)).add(Math.max(0, i - power + 3));
    });
  }
}
