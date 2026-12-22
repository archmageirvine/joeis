package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A328957 Numbers k such that sigma_0(k) != omega(k) * Omega(k), where sigma_0 = A000005, omega = A001221, Omega = A001222.
 * @author Gregory Morse
 */
public class A328957 extends FilterSequence {

  /** Construct the sequence. */
  public A328957() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !Functions.SIGMA.z(0, n).equals(Functions.BIG_OMEGA.z(n).multiply(Functions.OMEGA.z(n))));
  }
}
