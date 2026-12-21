package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248029 Least positive integer m such that m + n divides phi(m)*sigma(n), where phi(.) and sigma(.) are given by A000010 and A000203.
 * @author Gregory Morse
 */
public class A248029 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248029() {
    super(2, (n, m) -> Functions.PHI.z(m).multiply(Functions.SIGMA1.z(n)).mod((long) m + n) == 0, 1, ONE);
  }
}
