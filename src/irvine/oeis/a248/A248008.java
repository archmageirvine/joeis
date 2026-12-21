package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248008 Least positive integer m such that m + n divides sigma(m*n), where sigma(k) denotes the sum of all positive divisors of k.
 * @author Gregory Morse
 */
public class A248008 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248008() {
    super(1, (n, m) -> Functions.SIGMA1.z((long) m * n).mod((long) m + n) == 0, 1, ONE);
  }
}
