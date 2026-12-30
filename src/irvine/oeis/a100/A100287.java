package irvine.oeis.a100;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A100287 First occurrence of n in A100002; the least k such that A100002(k) = n.
 * @author Gregory Morse
 */
public class A100287 extends LambdaSequence {

  /** Construct the sequence. */
  public A100287() {
    super(1, n -> {
      long index = Math.multiplyExact(n, n - 1) + 1;
      for (long k = n - 1; k > 0; --k) {
        index = k * ((index - 1) / k);
      }
      return Z.valueOf(index);
    });
  }
}
