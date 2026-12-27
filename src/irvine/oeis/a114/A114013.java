package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A114013 Least multiple of prime(n) ending in digit 9.
 * @author Gregory Morse
 */
public class A114013 extends LambdaSequence {

  /** Construct the sequence. */
  public A114013() {
    super(4, n -> {
      final Z p = Functions.PRIME.z(n);
      final Z suffix = Z.NINE;
      final Z scale = Z.TEN.pow(suffix.toString().length());
      return suffix.add(scale.multiply(suffix.negate().multiply(scale.modInverse(p)).mod(p)));
    });
  }
}
