package irvine.oeis.a354;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A354181 Numbers whose number of divisors is not a 3-smooth number.
 * @author Gregory Morse
 */
public class A354181 extends FilterSequence {

  /** Construct the sequence. */
  public A354181() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      !new Q(Functions.SIGMA.z(0, n)).equals(new Q(Z.valueOf(2))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n), Z.valueOf(2)).longValueExact())
        .multiply(new Q(Z.valueOf(3)).pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n),
        Z.valueOf(3)).longValueExact()))));
  }
}
