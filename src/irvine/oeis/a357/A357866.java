package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A357866 a(n) is the greatest remainder of n divided by its sum of digits in any base &gt; 1.
 * @author Gregory Morse
 */
public class A357866 extends LambdaSequence {

  /** Construct the sequence. */
  public A357866() {
    super(1, n -> {
      long max = 0;
      for (long base = 2; base <= n; ++base) {
        max = Math.max(max, n % Functions.DIGIT_SUM.l(base, n));
      }
      return Z.valueOf(max);
    });
  }
}
