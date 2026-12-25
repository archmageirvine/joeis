package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A284278
 * @author Gregory Morse
 */
public class A284278 extends LambdaSequence {

  /** Construct the sequence. */
  public A284278() {
    super(1, n -> {
      final long k = n / 2 + 2;
      return (n & 1) == 0 ? Z.valueOf(k) : Z.valueOf(n > 1 && Z.valueOf(k).isProbablePrime() ? n + 2 : 2);
    });
  }
}
