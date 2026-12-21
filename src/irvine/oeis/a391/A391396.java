package irvine.oeis.a391;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A391396 Numbers k such that k and k+1 are both numbers whose number of divisors is 3 times a power of 2 (A377562).
 * @author Gregory Morse
 */
public class A391396 extends FilterSequence {

  /** Construct the sequence. */
  public A391396() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(0, n)).equals(new Q(Z.valueOf(3)).multiply(new Q(Z.valueOf(2))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n),
        Z.valueOf(2)).longValueExact()))) && new Q(Functions.SIGMA.z(0, n
        .add(1))).equals(new Q(Z.valueOf(3)).multiply(new Q(Z.valueOf(2))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n.add(1)), Z.valueOf(2)).longValueExact()))));
  }
}
