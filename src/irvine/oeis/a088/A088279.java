package irvine.oeis.a088;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A088279 Smallest n-digit palindrome beginning with n.
 * @author Gregory Morse
 */
public class A088279 extends LambdaSequence {

  /** Construct the sequence. */
  public A088279() {
    super(0, n -> {
      final long k = n + 1;
      return k == 1 ? Z.ONE : Z.TEN.pow(k - Functions.DIGIT_LENGTH.l(k)).multiply(k).add(Functions.REVERSE.z(k));
    });
  }
}
