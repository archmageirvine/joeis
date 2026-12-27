package irvine.oeis.a110;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110404 Least multiple of n which is a repeated reverse concatenation of digits of n where n == 1, 3, 7 or 9 (mod 10).
 * @author Gregory Morse
 */
public class A110404 extends LambdaSequence {

  /** Construct the sequence. */
  public A110404() {
    super(1, n -> {
      final long position = (n - 1) % 4;
      final Z m = Z.valueOf((n - 1) / 4).multiply(10).add(2 * position + (position < 2 ? 1 : 3));
      final Z block = Functions.REVERSE.z(m);
      final Z scale = Z.TEN.pow(block.toString().length());
      Z value = block;
      while (!value.mod(m).isZero()) {
        value = value.multiply(scale).add(block);
      }
      return value;
    });
  }
}
