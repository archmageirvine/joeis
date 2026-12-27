package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.LambdaSequence;

/**
 * A380885 a(n) is the smallest multiple m*n (m &gt; 1) of n which contains every decimal digit of n, including repetitions.
 * @author Gregory Morse
 */
public class A380885 extends LambdaSequence {

  /** Construct the sequence. */
  public A380885() {
    super(1, n -> leastMultiple(Z.valueOf(n)));
  }

  // 10*n always contains every digit of n, so this search terminates.
  static Z leastMultiple(final Z n) {
    final int[] digits = ZUtils.digitCounts(n);
    for (Z value = n.multiply2(); ; value = value.add(n)) {
      final int[] counts = ZUtils.digitCounts(value);
      int d = 0;
      while (d < digits.length && counts[d] >= digits[d]) {
        ++d;
      }
      if (d == digits.length) {
        return value;
      }
    }
  }
}
