package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175675 a(n) = smallest integer m&gt;=n such that sum of digits of n and m is &gt;=10.
 * @author Gregory Morse
 */
public class A175675 extends LambdaSequence {

  /** Construct the sequence. */
  public A175675() {
    super(0, n -> {
      final long target = 10 - Functions.DIGIT_SUM.l(n);
      long k = n;
      while (Functions.DIGIT_SUM.l(k) < target) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
