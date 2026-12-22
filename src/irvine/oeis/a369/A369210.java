package irvine.oeis.a369;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A369210 Numbers k such that the number of divisors of k^2 is a power of 3.
 * @author Gregory Morse
 */
public class A369210 extends FilterSequence {

  /** Construct the sequence. */
  public A369210() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(0, n.pow(2))).equals(new Q(Z.valueOf(3))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n.pow(2)), Z.valueOf(3)).longValueExact())));
  }
}
