package irvine.oeis.a132;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A132378 Smallest integer that starts with n and is divisible by every nonzero digit of n.
 * @author Gregory Morse
 */
public class A132378 extends LambdaSequence {

  /** Construct the sequence. */
  public A132378() {
    super(1, n -> {
      Z lcm = Z.ONE;
      for (long digits = n; digits != 0; digits /= 10) {
        if (digits % 10 != 0) {
          lcm = Functions.LCM.z(lcm, Z.valueOf(digits % 10));
        }
      }
      Z prefix = Z.valueOf(n);
      Z width = Z.ONE;
      while (true) {
        final Z delta = prefix.negate().mod(lcm);
        if (delta.compareTo(width) < 0) {
          return prefix.add(delta);
        }
        prefix = prefix.multiply(10);
        width = width.multiply(10);
      }
    });
  }
}
