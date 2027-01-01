package irvine.oeis.a377;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A377404 In the binary expansion of n, replace the first, third, fifth, etc. 1's by 0's.
 * @author Gregory Morse
 */
public class A377404 extends LambdaSequence {

  /** Construct the sequence. */
  public A377404() {
    super(0, n -> {
      long res = 0;
      boolean keep = false;
      for (long k = n; k != 0; k ^= Long.highestOneBit(k)) {
        if (keep) {
          res |= Long.highestOneBit(k);
        }
        keep = !keep;
      }
      return Z.valueOf(res);
    });
  }
}
