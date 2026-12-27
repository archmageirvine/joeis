package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A114011 Least multiple of prime(n) ending in digit 1.
 * @author Gregory Morse
 */
public class A114011 extends LambdaSequence {

  /** Construct the sequence. */
  public A114011() {
    super(4, n -> {
      final Z p = Functions.PRIME.z(n);
      final Z suffix = Z.ONE;
      final Z scale = Z.TEN.pow(suffix.toString().length());
      return suffix.add(scale.multiply(suffix.negate().multiply(scale.modInverse(p)).mod(p)));
    });
  }
}
