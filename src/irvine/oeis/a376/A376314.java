package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A376314 Nonnegative numbers k with digital sum d such that any positive integer &lt;= d is the sum of contiguous digits of k.
 * @author Gregory Morse
 */
public class A376314 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A376314() {
    super(1, 0, n -> {
      final String s = n.toString();
      final boolean[] seen = new boolean[9 * s.length() + 1];
      int count = 0;
      for (int i = 0; i < s.length(); ++i) {
        int sum = 0;
        for (int j = i; j < s.length(); ++j) {
          sum += s.charAt(j) - '0';
          if (sum > 0 && !seen[sum]) {
            seen[sum] = true;
            ++count;
          }
        }
      }
      return count == Functions.DIGIT_SUM.i(n);
    });
  }
}
