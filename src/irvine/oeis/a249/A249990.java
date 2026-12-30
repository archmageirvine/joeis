package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A249990 Start with the natural numbers, reverse the order in each pair, skip one pair, reverse the order in each triple, skip one triple, and so on.
 * @author Gregory Morse
 */
public class A249990 extends LambdaSequence {

  /** Construct the sequence. */
  public A249990() {
    super(1, n -> {
      long pos = n - 1;
      long k = 2;
      while (pos >= k) {
        pos -= k++;
      }
      // Undo the reversals, restoring each previously skipped block.
      pos = k - 1 - pos;
      while (--k >= 2) {
        pos += 2 * k - 1 - 2 * (pos % k);
      }
      return Z.valueOf(pos + 1);
    });
  }
}
