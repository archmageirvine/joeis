package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110737 Row sums in A112668.
 * @author Gregory Morse
 */
public class A110737 extends LambdaSequence {

  /** Construct the sequence. */
  public A110737() {
    super(1, n -> {
      final Z k = A110738.ratio(n);
      return n == 1 ? Z.ONE : k.pow(n).subtract(1).divide(k.subtract(1));
    });
  }
}
