package irvine.oeis.a114;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A114797 a(n) = n multiplied by the least nontrivial nondivisor of n.
 * @author Gregory Morse
 */
public class A114797 extends LambdaSequence {

  /** Construct the sequence. */
  public A114797() {
    super(3, n -> {
      long k = 2;
      while (n % k == 0) {
        ++k;
      }
      return Z.valueOf(n).multiply(k);
    });
  }
}
