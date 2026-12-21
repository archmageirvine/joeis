package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248030 Least positive integer m such that m + n divides sigma(m)*phi(n), where sigma(.) and phi(.) are given by A000203 and A000010.
 * @author Gregory Morse
 */
public class A248030 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248030() {
    super(1, (n, m) -> Functions.SIGMA1.z(m).multiply(Functions.PHI.z(n)).mod((long) m + n) == 0, 1, ONE);
  }
}
