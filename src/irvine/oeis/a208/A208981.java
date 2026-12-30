package irvine.oeis.a208;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A208981 Number of iterations required to reach a power of 2 in the 3x+1 sequence starting at n.
 * @author Gregory Morse
 */
public class A208981 extends LambdaSequence {

  /** Construct the sequence. */
  public A208981() {
    super(1, n -> {
      Z k = Z.valueOf(n);
      long count = 0;
      while (k.bitCount() != 1) {
        k = k.isEven() ? k.divide2() : k.multiply(3).add(1);
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
