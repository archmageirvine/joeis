package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A240960 Numbers m such that sigma(m) - phi(m) = tau(m)^omega(m), where sigma=A000203, phi=A000010, tau=A000005 and omega=A001221.
 * @author Gregory Morse
 */
public class A240960 extends FilterSequence {

  /** Construct the sequence. */
  public A240960() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(1, n).subtract(Functions.PHI.z(n))).equals(new Q(Functions.SIGMA.z(0, n))
        .pow(Functions.OMEGA.z(n).longValueExact())));
  }
}
