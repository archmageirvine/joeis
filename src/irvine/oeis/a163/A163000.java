package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A163000 Count of integers x in [0,n] satisfying A000120(x) + A000120(n-x) = A000120(n) + 1.
 * @author Gregory Morse
 */
public class A163000 extends LambdaSequence {

  /**
   * Count decompositions with the given number of binary carries.
   * @param carries number of carries
   */
  protected A163000(final int carries) {
    super(0, n -> {
      final int target = Long.bitCount(n) + carries;
      long count = 0;
      for (long k = 0; k <= n; ++k) {
        if (Long.bitCount(k) + Long.bitCount(n - k) == target) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }

  /** Construct the sequence. */
  public A163000() {
    this(1);
  }
}
