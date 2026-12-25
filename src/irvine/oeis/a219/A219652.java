package irvine.oeis.a219;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A219652 Number of steps to reach 0 starting with n and using the iterated process:  x -&gt; x - (sum of digits in factorial expansion of x).
 * @author Gregory Morse
 */
public class A219652 extends LambdaSequence {

  /** Construct the sequence. */
  public A219652() {
    super(0, n -> entry(n));
  }

  private static Z entry(final long n) {

    long x = n;
    long steps = 0;
    while (x > 0) {
      x -= FactorialDigitArithmetic.sum(Z.valueOf(x));
      ++steps;
    }
    return Z.valueOf(steps);
  }
}
