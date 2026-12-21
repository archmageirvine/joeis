package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A367588 Number of integer partitions of n with exactly two distinct parts, both appearing with the same multiplicity.
 * @author Gregory Morse
 */
public class A367588 extends LambdaSequence {

  /** Construct the sequence. */
  public A367588() {
    // Each divisor d of n contributes floor((d - 1) / 2) pairs.
    super(0, n -> n == 0 ? Z.ZERO : Functions.SIGMA1.z(n).subtract(Functions.SIGMA0.z(n)).subtract((n & 1) == 0 ? Functions.SIGMA0.z(n / 2) : Z.ZERO).divide2());
  }
}
