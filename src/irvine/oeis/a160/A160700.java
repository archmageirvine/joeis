package irvine.oeis.a160;
// manually 2021-06-23

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A160700 a(n) = if n&lt;16 then n else a(floor(n/16)) XOR (n mod 16).
 * @author Georg Fischer
 */
public class A160700 extends LambdaSequence {

  /** Construct the sequence. */
  public A160700() {
    super(0, n -> {
      long xor = 0;
      for (long k = n; k != 0; k >>>= 4) {
        xor ^= k & 15;
      }
      return Z.valueOf(xor);
    });
  }
}
