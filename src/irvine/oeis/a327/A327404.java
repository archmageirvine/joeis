package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327404 Quotient of n over the maximum divisor of n that is 2 or whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A327404 extends LambdaSequence {

  /** Construct the sequence. */
  public A327404() {
    super(1, n -> Z.valueOf(n).divide(PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.COMMON_DIVISOR_OR_TWO)));
  }
}
