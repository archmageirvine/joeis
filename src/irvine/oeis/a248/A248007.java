package irvine.oeis.a248;

import irvine.math.function.Functions;
import irvine.oeis.LeastLambdaSequence;

/**
 * A248007 Least positive integer m such that m + n divides phi(m)*phi(n), where phi(.) is Euler's totient function.
 * @author Gregory Morse
 */
public class A248007 extends LeastLambdaSequence {

  /** Construct the sequence. */
  public A248007() {
    super(7, (n, m) -> Functions.PHI.z(m).multiply(Functions.PHI.z(n)).mod((long) m + n) == 0, 1, ONE);
  }
}
