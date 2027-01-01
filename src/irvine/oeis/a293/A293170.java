package irvine.oeis.a293;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A293170 Number of distinct subsequences of the binary expansion of n.
 * @author Gregory Morse
 */
public class A293170 extends LambdaSequence {

  /** Construct the sequence. */
  public A293170() {
    super(0, n -> {
      Z count = Z.ONE;
      final Z[] last = {Z.ZERO, Z.ZERO};
      for (final char c : Long.toBinaryString(n).toCharArray()) {
        final int d = c - '0';
        final Z next = count.multiply2().subtract(last[d]);
        last[d] = count;
        count = next;
      }
      return count;
    });
  }
}
