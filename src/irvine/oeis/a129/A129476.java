package irvine.oeis.a129;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129476 a(n) is the concatenation in increasing order of all single-digit divisors of n.
 * @author Gregory Morse
 */
public class A129476 extends LambdaSequence {

  /** Construct the sequence. */
  public A129476() {
    super(1, n -> {
      long v = 0;
      for (int k = 1; k < 10; ++k) {
        if (n % k == 0) {
          v = 10 * v + k;
        }
      }
      return Z.valueOf(v);
    });
  }
}
