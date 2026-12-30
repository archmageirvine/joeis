package irvine.oeis.a197;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A197183 Number of partitions of n^2 into distinct factorials.
 * @author Gregory Morse
 */
public class A197183 extends LambdaSequence {

  /** Construct the sequence. */
  public A197183() {
    super(0, n -> {
      Z t = Z.valueOf(n).square();
      for (long k = 2; !t.isZero(); ++k) {
        if (t.mod(k) > 1) {
          return Z.ZERO;
        }
        t = t.divide(k);
      }
      return Z.ONE;
    });
  }
}
