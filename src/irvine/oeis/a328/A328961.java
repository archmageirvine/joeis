package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A328961 Positive integers n such that sigma_0(n) - 3 = (omega(n) - 1) * nu(n), where sigma_0 = A000005, nu = A001221, omega = A001222.
 * @author Gregory Morse
 */
public class A328961 extends FilterSequence {

  /** Construct the sequence. */
  public A328961() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, n).subtract(3).equals(Functions.BIG_OMEGA.z(n).subtract(1)
        .multiply(Functions.OMEGA.z(n))));
  }
}
