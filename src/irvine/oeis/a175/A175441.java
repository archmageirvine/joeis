package irvine.oeis.a175;

import irvine.math.q.Q;
import irvine.math.q.Rationals;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A175441 Denominator of the harmonic mean of the first n positive integers.
 * @author Gregory Morse
 */
public class A175441 extends LambdaSequence {

  /** Construct the sequence. */
  public A175441() {
    super(1, n ->
      new Q(Z.valueOf(n)).divide(Rationals.SINGLETON.sum(1, n, k -> new Q(1, k))).den());
  }
}
