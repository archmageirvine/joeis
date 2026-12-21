package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A372690 Numbers k such that k and k+1 are both numbers whose number of divisors is a power of 2 (A036537).
 * @author Gregory Morse
 */
public class A372690 extends FilterSequence {

  /** Construct the sequence. */
  public A372690() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      new Q(Functions.SIGMA.z(0, n)).equals(new Q(Z.valueOf(2))
        .pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n),
        Z.valueOf(2)).longValueExact())) && new Q(Functions.SIGMA.z(0, n
        .add(1))).equals(new Q(Z.valueOf(2)).pow(Functions.VALUATION.z(Functions.SIGMA.z(0, n.add(1)),
        Z.valueOf(2)).longValueExact())));
  }
}
