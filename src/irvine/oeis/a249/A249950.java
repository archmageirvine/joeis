package irvine.oeis.a249;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A249950 Numerator of the harmonic mean of the first n cubes.
 * @author Gregory Morse
 */
public class A249950 extends LambdaSequence {

  /** Construct the sequence. */
  public A249950() {
    super(1, n ->
      new Q(Z.valueOf(n)).divide(Rationals.SINGLETON.sum(1, n, k -> new Q(1, Z.valueOf(k).pow(3)))).num());
  }
}
