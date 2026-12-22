package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A137564 a(n) is the number formed by removing from n all duplicate digits except the leftmost copy of each.
 * @author Gregory Morse
 */
public class A137564 extends LambdaSequence {

  /** Construct the sequence. */
  public A137564() {
    super(0, n -> removeDuplicates(Z.valueOf(n)));
  }

  /**
   * Remove repeated digits, retaining each leftmost occurrence.
   * @param n nonnegative integer
   * @return the digits in their original order
   */
  public static Z removeDuplicates(final Z n) {
    int seen = 0;
    long result = 0;
    for (final char c : n.toString().toCharArray()) {
      final int d = c - '0';
      final int bit = 1 << d;
      if ((seen & bit) == 0) {
        seen |= bit;
        result = 10 * result + d;
      }
    }
    return Z.valueOf(result);
  }
}
