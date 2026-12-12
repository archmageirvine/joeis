package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327406 Number of steps to reach a fixed point starting with n and repeatedly taking the quotient by the maximum divisor that is 1 or whose prime indices have a common divisor &gt; 1 (A327405, A327656).
 * @author Gregory Morse
 */
public class A327406 extends LambdaSequence {

  /** Construct the sequence. */
  public A327406() {
    super(1, n -> PrimeIndexDivisors.steps(Z.valueOf(n), Rule.COMMON_DIVISOR));
  }
}
