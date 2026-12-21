package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248006 Least positive integer m such that m + n divides phi(m*n), where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A248006 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248006() {
    super(3, (n, m) -> Functions.PHI.z((long) m * n).mod((long) m + n) == 0, 1, ONE);
  }
}
