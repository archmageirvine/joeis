package irvine.oeis.a350;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;
import java.util.HashSet;
import java.util.Set;

/**
 * A350651 a(n) is the size of the orbit of n under repeated application of A350229 (the sum of a number and its balanced ternary digits).
 * @author Gregory Morse
 */
public class A350651 extends LambdaSequence {

  /** Construct the sequence. */
  public A350651() {
    this(0);
  }

  /**
   * Select the orbit statistic.
   * @param mode 0 for size, 1 for minimum, 2 for maximum
   */
  protected A350651(final int mode) {
    super(0, n -> statistic(n, mode));
  }

  private static Z statistic(final long n, final int mode) {
    final Set<Long> seen = new HashSet<>();
    long min = n;
    long max = n;
    long k = n;
    while (seen.add(k)) {
      min = Math.min(min, k);
      max = Math.max(max, k);
      k += BalancedTernaryArithmetic.digitSum(k);
    }
    return Z.valueOf(mode == 0 ? seen.size() : mode == 1 ? min : max);
  }
}
