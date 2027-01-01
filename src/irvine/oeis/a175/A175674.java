package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175674 a(n) = smallest integer m&gt;=0 such that sum of digits of n and m is &gt;=10.
 * @author Gregory Morse
 */
public class A175674 extends LambdaSequence {

  /** Construct the sequence. */
  public A175674() {
    super(0, n -> {
      final long target = 10 - Functions.DIGIT_SUM.l(n);
      long k = 0;
      while (Functions.DIGIT_SUM.l(k) < target) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
