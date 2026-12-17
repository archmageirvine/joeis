package irvine.oeis.a353;

import irvine.math.z.Z;
import irvine.oeis.a038.A038178;

/**
 * A353907 Numbers k such that k equals {alternating sum of digits of k} raised to the power of {number of digits of k}.
 * @author Georg Fischer
 */
public class A353907 extends A038178 {

  private static int alternatingSum(final Z n) {
    final String s = n.toString();
    int sum = 0;
    for (int k = 0; k < s.length(); ++k) {
      sum = s.charAt(k) - '0' - sum;
    }
    return sum;
  }

  /** Construct the sequence. */
  public A353907() {
    super(1, A353907::alternatingSum);
  }
}
