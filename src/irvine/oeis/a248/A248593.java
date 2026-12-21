package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248593 Least positive integer m such that m + n divides F(m), where F(m) is the m-th Fibonacci number given by A000045.
 * @author Gregory Morse
 */
public class A248593 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248593() {
    super(1, (n, m) -> Functions.FIBONACCI.z(m).mod((long) m + n) == 0, 1, ONE);
  }
}
